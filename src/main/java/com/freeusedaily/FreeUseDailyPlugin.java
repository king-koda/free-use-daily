package com.freeusedaily;

import com.google.inject.Provides;
import java.awt.Color;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.EnumMap;
import java.util.Map;
import javax.inject.Inject;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.WorldType;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.gameval.VarbitID;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.game.ItemManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.infobox.InfoBox;
import net.runelite.client.ui.overlay.infobox.InfoBoxManager;

@PluginDescriptor(
    name = "Free Use Daily",
    description = "Track recurring Achievement Diary rewards in infoboxes and game chat",
    tags = {"daily", "weekly", "diary", "rewards"}
)
public class FreeUseDailyPlugin extends Plugin
{
    private static final String LAST_TEARS_DAY = "lastTearsDay";
    private static final int TEARS_RESET_DAYS = 7;
    private static final DiaryReward[] REWARDS = DiaryReward.values();

    @Inject private Client client;
    @Inject private ConfigManager configManager;
    @Inject private FreeUseDailyConfig config;
    @Inject private ItemManager itemManager;
    @Inject private InfoBoxManager infoBoxManager;

    private final Map<DiaryReward, RewardBox> boxes = new EnumMap<>(DiaryReward.class);
    private boolean checkLoginRemindersOnNextTick;
    private boolean wasCollectingTears;

    @Provides
    FreeUseDailyConfig provideConfig(ConfigManager manager)
    {
        return manager.getConfig(FreeUseDailyConfig.class);
    }

    @Override
    protected void startUp()
    {
        checkLoginRemindersOnNextTick = true;
    }

    @Override
    protected void shutDown()
    {
        wasCollectingTears = false;
        clearBoxes();
    }

    @Subscribe
    public void onGameStateChanged(GameStateChanged event)
    {
        switch (event.getGameState())
        {
            case LOGIN_SCREEN:
            case LOGIN_SCREEN_AUTHENTICATOR:
            case LOGGING_IN:
                checkLoginRemindersOnNextTick = true;
                // Fall through to clear state from the previous session.
            case HOPPING:
            case CONNECTION_LOST:
                wasCollectingTears = false;
                clearBoxes();
                break;
            default:
                break;
        }
    }

    @Subscribe
    public void onGameTick(GameTick event)
    {
        boolean readyToReadPlayerState = client.getGameState() == GameState.LOGGED_IN
            && client.getLocalPlayer() != null;
        if (!readyToReadPlayerState)
        {
            return;
        }

        boolean onMembersWorld = client.getWorldType().contains(WorldType.MEMBERS);
        if (!onMembersWorld)
        {
            clearBoxes();
            return;
        }

        recordTearsVisitWhenCollectingEnds();
        boolean sendLoginReminder = checkLoginRemindersOnNextTick && config.loginMessages();
        checkLoginRemindersOnNextTick = false;
        for (DiaryReward reward : REWARDS)
        {
            updateRewardInfobox(reward, sendLoginReminder);
        }
    }

    private void updateRewardInfobox(DiaryReward reward, boolean sendLoginReminder)
    {
        boolean isSubscribed = Boolean.TRUE.equals(
            configManager.getConfiguration(FreeUseDailyConfig.GROUP, reward.key, boolean.class));
        if (!isSubscribed)
        {
            removeBox(reward);
            return;
        }

        int diaryAllowance = reward.limit(client);
        boolean rewardIsUnlocked = diaryAllowance != 0;
        if (!rewardIsUnlocked)
        {
            removeBox(reward);
            return;
        }

        boolean isUnlimitedTeleport = diaryAllowance == DiaryReward.UNLIMITED;
        if (isUnlimitedTeleport)
        {
            if (config.hideInfiniteTeleports())
            {
                removeBox(reward);
            }
            else
            {
                show(reward, "∞", "Unlimited teleports to " + reward.destination, false);
            }
            return;
        }

        // Tears of Guthix uses the last observed visit date instead of a daily usage counter.
        if (reward == DiaryReward.TEARS)
        {
            updateTearsReminder(reward, sendLoginReminder);
            return;
        }

        int remaining = reward.remaining(client, diaryAllowance);
        if (remaining == 0)
        {
            removeBox(reward);
            return;
        }
        RewardBox box = getOrCreateBox(reward);
        if (box.remaining != remaining)
        {
            box.remaining = remaining;
            box.count = Integer.toString(remaining);
            box.setTooltip(String.format(reward.description, remaining));
        }
        if (sendLoginReminder)
        {
            sendReminder(box.getTooltip());
        }
    }

    private void recordTearsVisitWhenCollectingEnds()
    {
        boolean isCollectingTears = client.getVarbitValue(VarbitID.TOG_MINIGAME_COLLECTING) != 0;
        boolean justStoppedCollecting = wasCollectingTears && !isCollectingTears;
        if (justStoppedCollecting)
        {
            configManager.setRSProfileConfiguration(FreeUseDailyConfig.GROUP, LAST_TEARS_DAY, currentUtcDay());
        }
        wasCollectingTears = isCollectingTears;
    }

    private void updateTearsReminder(DiaryReward reward, boolean sendLoginReminder)
    {
        if (wasCollectingTears)
        {
            removeBox(reward);
            return;
        }

        Long lastVisitDay = configManager.getRSProfileConfiguration(FreeUseDailyConfig.GROUP, LAST_TEARS_DAY, long.class);
        if (lastVisitDay == null)
        {
            show(reward, "?", "Check your Tears of Guthix eligibility with Juna", sendLoginReminder);
        }
        else if (currentUtcDay() - lastVisitDay >= TEARS_RESET_DAYS)
        {
            show(reward, "", reward.description, sendLoginReminder);
        }
        else
        {
            removeBox(reward);
        }
    }

    private static long currentUtcDay()
    {
        return LocalDate.now(ZoneOffset.UTC).toEpochDay();
    }

    private void show(DiaryReward reward, String count, String message, boolean sendLoginReminder)
    {
        RewardBox box = getOrCreateBox(reward);
        if (!count.equals(box.count) || !message.equals(box.getTooltip()))
        {
            box.remaining = 0;
            box.count = count;
            box.setTooltip(message);
        }
        if (sendLoginReminder)
        {
            sendReminder(message);
        }
    }

    private RewardBox getOrCreateBox(DiaryReward reward)
    {
        int itemId = reward.iconItemId(client);
        RewardBox box = boxes.get(reward);
        if (box == null || box.itemId != itemId)
        {
            removeBox(reward);
            box = new RewardBox(reward, itemId);
            infoBoxManager.addInfoBox(box);
            boxes.put(reward, box);
        }
        return box;
    }

    private void sendReminder(String message)
    {
        String punctuation = message.endsWith(".") ? "" : ".";
        client.addChatMessage(ChatMessageType.CONSOLE, "", "[Free Use Daily] " + message + punctuation, "", false);
    }

    private void removeBox(DiaryReward reward)
    {
        RewardBox box = boxes.remove(reward);
        if (box != null)
        {
            infoBoxManager.removeInfoBox(box);
        }
    }

    private void clearBoxes()
    {
        boxes.values().forEach(infoBoxManager::removeInfoBox);
        boxes.clear();
    }

    private final class RewardBox extends InfoBox
    {
        private final DiaryReward reward;
        private final int itemId;
        private int remaining;
        private String count = "";

        private RewardBox(DiaryReward reward, int itemId)
        {
            super(itemManager.getImage(itemId), FreeUseDailyPlugin.this);
            this.reward = reward;
            this.itemId = itemId;
        }

        @Override
        public String getName()
        {
            return super.getName() + "_" + reward.key;
        }

        @Override
        public String getText()
        {
            return count;
        }

        @Override
        public Color getTextColor()
        {
            return Color.WHITE;
        }
    }
}
