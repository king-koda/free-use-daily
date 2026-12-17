package com.freeusedaily;

import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import net.runelite.api.Client;
import net.runelite.api.gameval.VarbitID;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DiaryRewardTest
{
    private final Map<Integer, Integer> varbits = new HashMap<>();
    private final Client client = (Client) Proxy.newProxyInstance(Client.class.getClassLoader(),
        new Class<?>[]{Client.class}, (proxy, method, args) ->
        {
            if (method.getName().equals("getVarbitValue") && args.length == 1)
            {
                return varbits.getOrDefault((Integer) args[0], 0);
            }
            throw new UnsupportedOperationException(method.getName());
        });

    @Test
    public void usesHighestClaimedTierAndHidesClaimedRunes()
    {
        assertEquals(0, DiaryReward.LUNDAIL.limit(client));
        varbits.put(VarbitID.WILDERNESS_EASY_REWARD, 1);
        varbits.put(VarbitID.WILDERNESS_DIARY_MEDIUM_COMPLETE, 1);
        assertEquals(40, DiaryReward.LUNDAIL.limit(client));
        varbits.put(VarbitID.WILDERNESS_MEDIUM_REWARD, 1);
        int limit = DiaryReward.LUNDAIL.limit(client);
        assertEquals(80, limit);
        assertEquals(80, DiaryReward.LUNDAIL.remaining(client, limit));
        varbits.put(VarbitID.LUNDAIL_LAST_CLAIMED, 1);
        assertEquals(0, DiaryReward.LUNDAIL.remaining(client, limit));
    }

    @Test
    public void tracksPartialUseAndDetectsUnlimitedUpgrade()
    {
        varbits.put(VarbitID.ARDOUGNE_MEDIUM_REWARD, 1);
        varbits.put(VarbitID.ARDOUGNE_CLOAK_LOWBITS, 2);
        int limit = DiaryReward.ARDOUGNE_FARM.limit(client);
        assertEquals(1, DiaryReward.ARDOUGNE_FARM.remaining(client, limit));
        varbits.put(VarbitID.ARDOUGNE_ELITE_REWARD, 1);
        assertEquals(DiaryReward.UNLIMITED, DiaryReward.ARDOUGNE_FARM.limit(client));
    }

    @Test
    public void slimePitReturnsAsUnlimitedAtElite()
    {
        varbits.put(VarbitID.MORYTANIA_MEDIUM_REWARD, 1);
        assertEquals(5, DiaryReward.SLIME_PIT.limit(client));
        varbits.put(VarbitID.MORYTANIA_HARD_REWARD, 1);
        assertEquals(0, DiaryReward.SLIME_PIT.limit(client));
        varbits.put(VarbitID.MORYTANIA_ELITE_REWARD, 1);
        assertEquals(DiaryReward.UNLIMITED, DiaryReward.SLIME_PIT.limit(client));
    }
}
