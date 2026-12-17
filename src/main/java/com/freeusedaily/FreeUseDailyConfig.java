package com.freeusedaily;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;

@ConfigGroup(FreeUseDailyConfig.GROUP)
public interface FreeUseDailyConfig extends Config
{
    String GROUP = "freeDaily";

    @ConfigSection(name = "Daily collections", description = "Items and material rewards", position = 0)
    String COLLECT = "collections";

    @ConfigSection(name = "Daily perks", description = "Limited-use diary perks", position = 1)
    String PERKS = "perks";

    @ConfigSection(name = "Weekly", description = "Weekly diary bonuses", position = 2)
    String WEEKLY = "weekly";

    @ConfigItem(keyName = "loginMessages", name = "Login reminders",
        description = "Show subscribed rewards in the game chat at login.", position = 0)
    default boolean loginMessages()
    {
        return true;
    }

    @ConfigItem(keyName = "hideInfiniteTeleports", name = "Hide infinite teleports",
        description = "Hide infoboxes for subscribed teleports once they become unlimited.", position = 1)
    default boolean hideInfiniteTeleports()
    {
        return false;
    }

    @ConfigItem(keyName = "lundail", name = "Lundail's runes",
        description = "Show the infobox and login reminder for Lundail's runes.", section = COLLECT, position = 0)
    default boolean lundail()
    {
        return false;
    }

    @ConfigItem(keyName = "zaff", name = "Zaff's battlestaves",
        description = "Show the infobox and login reminder for Zaff's battlestaves.", section = COLLECT, position = 1)
    default boolean zaff()
    {
        return false;
    }

    @ConfigItem(keyName = "cromperty", name = "Cromperty's pure essence",
        description = "Show the infobox and login reminder for Cromperty's pure essence.", section = COLLECT, position = 2)
    default boolean cromperty()
    {
        return false;
    }

    @ConfigItem(keyName = "flax", name = "Flax keeper exchange",
        description = "Show the infobox and login reminder for Flax keeper exchange.", section = COLLECT, position = 3)
    default boolean flax()
    {
        return false;
    }

    @ConfigItem(keyName = "rantz", name = "Rantz's ogre arrows",
        description = "Show the infobox and login reminder for Rantz's ogre arrows.", section = COLLECT, position = 4)
    default boolean rantz()
    {
        return false;
    }

    @ConfigItem(keyName = "robin", name = "Robin's slime and bonemeal",
        description = "Show the infobox and login reminder for Robin's slime and bonemeal.", section = COLLECT, position = 5)
    default boolean robin()
    {
        return false;
    }

    @ConfigItem(keyName = "thirus", name = "Thirus's dynamite",
        description = "Show the infobox and login reminder for Thirus's dynamite.", section = COLLECT, position = 6)
    default boolean thirus()
    {
        return false;
    }

    @ConfigItem(keyName = "coal", name = "Coal truck banking",
        description = "Show the infobox and login reminder for Coal truck banking.", section = COLLECT, position = 8)
    default boolean coal()
    {
        return false;
    }

    @ConfigItem(keyName = "prayer", name = "Falador shield Prayer",
        description = "Show the infobox and login reminder for Falador shield Prayer.", section = PERKS, position = 9)
    default boolean prayer()
    {
        return false;
    }

    @ConfigItem(keyName = "energy", name = "Explorer's ring run energy",
        description = "Show the infobox and login reminder for Explorer's ring run energy.", section = PERKS, position = 10)
    default boolean energy()
    {
        return false;
    }

    @ConfigItem(keyName = "alchemy", name = "Explorer's ring alchemy",
        description = "Show the infobox and login reminder for Explorer's ring alchemy.", section = PERKS, position = 11)
    default boolean alchemy()
    {
        return false;
    }

    @ConfigItem(keyName = "cabbage", name = "Cabbage patch teleports",
        description = "Show the infobox and login reminder for Cabbage patch teleports.", section = PERKS, position = 12)
    default boolean cabbage()
    {
        return false;
    }

    @ConfigItem(keyName = "ardougne_farm", name = "Ardougne farm teleports",
        description = "Show the infobox and login reminder for Ardougne farm teleports.", section = PERKS, position = 13)
    default boolean ardougne_farm()
    {
        return false;
    }

    @ConfigItem(keyName = "rellekka", name = "Rellekka teleports",
        description = "Show the infobox and login reminder for Rellekka teleports.", section = PERKS, position = 14)
    default boolean rellekka()
    {
        return false;
    }

    @ConfigItem(keyName = "nardah", name = "Nardah teleports",
        description = "Show the infobox and login reminder for Nardah teleports.", section = PERKS, position = 15)
    default boolean nardah()
    {
        return false;
    }

    @ConfigItem(keyName = "slime_pit", name = "Ectofuntus slime pit teleports",
        description = "Show the infobox and login reminder for Ectofuntus slime pit teleports.", section = PERKS, position = 16)
    default boolean slime_pit()
    {
        return false;
    }

    @ConfigItem(keyName = "fountain", name = "Fountain of Rune teleport",
        description = "Show the infobox and login reminder for Fountain of Rune teleport.", section = PERKS, position = 17)
    default boolean fountain()
    {
        return false;
    }

    @ConfigItem(keyName = "sherlock", name = "Sherlock teleport",
        description = "Show the infobox and login reminder for Sherlock teleport.", section = PERKS, position = 18)
    default boolean sherlock()
    {
        return false;
    }

    @ConfigItem(keyName = "piscatoris", name = "Piscatoris teleport",
        description = "Show the infobox and login reminder for Piscatoris teleport.", section = PERKS, position = 19)
    default boolean piscatoris()
    {
        return false;
    }

    @ConfigItem(keyName = "woodland", name = "Kourend Woodland teleports",
        description = "Show the infobox and login reminder for Kourend Woodland teleports.", section = PERKS, position = 20)
    default boolean woodland()
    {
        return false;
    }

    @ConfigItem(keyName = "karuulm", name = "Mount Karuulm teleports",
        description = "Show the infobox and login reminder for Mount Karuulm teleports.", section = PERKS, position = 21)
    default boolean karuulm()
    {
        return false;
    }

    @ConfigItem(keyName = "fight_caves", name = "Fight Caves resurrection",
        description = "Show the infobox and login reminder for Fight Caves resurrection.", section = PERKS, position = 22)
    default boolean fight_caves()
    {
        return false;
    }

    @ConfigItem(keyName = "zulrah", name = "Zulrah resurrection",
        description = "Show the infobox and login reminder for Zulrah resurrection.", section = PERKS, position = 23)
    default boolean zulrah()
    {
        return false;
    }

    @ConfigItem(keyName = "tears", name = "Tears of Guthix bonus XP",
        description = "Show the infobox and login reminder for Tears of Guthix bonus XP.", section = WEEKLY, position = 24)
    default boolean tears()
    {
        return false;
    }
}
