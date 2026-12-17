package com.freeusedaily;

import net.runelite.api.Client;
import net.runelite.api.gameval.ItemID;

import static net.runelite.api.gameval.VarbitID.*;

enum DiaryReward
{
    LUNDAIL("lundail", ItemID.CATALYTIC_TALISMAN, "Collect %d free catalytic runes from Lundail",
        WILDERNESS_EASY_REWARD, LUNDAIL_LAST_CLAIMED, Use.ONCE, 40, 80, 120, 200),
    ZAFF("zaff", ItemID.BATTLESTAFF, "Buy %d battlestaves from Zaff for 7,000 coins each",
        VARROCK_EASY_REWARD, ZAFF_LAST_CLAIMED, Use.ONCE, 15, 30, 60, 120),
    CROMPERTY("cromperty", ItemID.BLANKRUNE_HIGH, "Collect %d free pure essence from Wizard Cromperty",
        ARDOUGNE_EASY_REWARD, ARDOUGNE_FREE_ESSENCE, Use.ONCE, 0, 100, 150, 250),
    FLAX("flax", ItemID.BOW_STRING, "Exchange %d noted flax for bow strings at the Flax keeper",
        KANDARIN_EASY_REWARD, SEERS_FREE_FLAX, Use.ONCE, 30, 60, 120, 250),
    RANTZ("rantz", ItemID.OGRE_ARROW, "Collect %d free ogre arrows from Rantz",
        WESTERN_EASY_REWARD, WESTERN_RANTZ_ARROWS, Use.ONCE, 25, 50, 100, 150),
    ROBIN("robin", ItemID.BUCKET_ECTOPLASM, "Collect up to %d buckets of slime and exchange bones for bonemeal at Robin",
        MORYTANIA_EASY_REWARD, MORYTANIA_SLIME_CLAIMED, Use.COUNT, 0, 13, 26, 39),
    THIRUS("thirus", ItemID.LOVAKENGJ_DYNAMITE_FUSED, "Collect %d free dynamite from Thirus",
        KOUREND_EASY_REWARD, KOUREND_FREE_DYNAMITE, Use.ONCE, 0, 20, 40, 80),
    COAL("coal", ItemID.COAL, "Send up to %d more coal directly to your bank using the coal trucks",
        KANDARIN_EASY_REWARD, SEERS_200_COAL_DEPOSIT, Use.COUNT, 0, 0, 0, 200),
    PRAYER("prayer", ItemID.FALADOR_SHIELD_EASY, "%d Prayer restores remaining on your Falador shield",
        FALADOR_EASY_REWARD, FALADOR_SHIELD_RECHARGE, Use.COUNT, 1, 1, 1, 2),
    ENERGY("energy", ItemID.LUMBRIDGE_RING_EASY, "%d run energy restores remaining on your Explorer's ring",
        LUMBRIDGE_EASY_REWARD, LUMBRIDGE_ENERGY_RESTORE, Use.COUNT, 2, 3, 4, 3),
    ALCHEMY("alchemy", ItemID.LUMBRIDGE_RING_ELITE, "%d free alchemy casts remaining on your Explorer's ring",
        LUMBRIDGE_EASY_REWARD, LUMBRIDGE_FREE_ALCHS, Use.COUNT, 30, 30, 30, 30),
    CABBAGE("cabbage", ItemID.CABBAGE,
        LUMBRIDGE_EASY_REWARD, LUMBRIDGE_CABBAGE_TELEPORT, Use.COUNT, 0, 3, DiaryReward.UNLIMITED, DiaryReward.UNLIMITED, "the cabbage patch"),
    ARDOUGNE_FARM("ardougne_farm", ItemID.ARDY_CAPE_MEDIUM,
        ARDOUGNE_EASY_REWARD, ARDOUGNE_CLOAK_LOWBITS, Use.COUNT, 0, 3, 5, DiaryReward.UNLIMITED, "the Ardougne farm"),
    RELLEKKA("rellekka", ItemID.FREMENNIK_BOOTS_EASY,
        FREMENNIK_EASY_REWARD, FREMENNIK_BASIC_TELEPORT, Use.COUNT, 1, 3, 5, DiaryReward.UNLIMITED, "Rellekka"),
    NARDAH("nardah", ItemID.DESERT_AMULET_MEDIUM,
        DESERT_EASY_REWARD, DESERT_NARDAH_TELEPORT, Use.ONCE, 0, 1, 1, DiaryReward.UNLIMITED, "Nardah"),
    SLIME_PIT("slime_pit", ItemID.MORYTANIA_LEGS_EASY,
        MORYTANIA_EASY_REWARD, MORYTANIA_LEGS_LAST_TELEPORT, Use.COUNT, 2, 5, 0, DiaryReward.UNLIMITED, "the Ectofuntus slime pit"),
    FOUNTAIN("fountain", ItemID.WILDERNESS_SWORD_HARD,
        WILDERNESS_EASY_REWARD, WILDERNESS_SWORD_LAST_TELEPORT, Use.ONCE, 0, 0, 1, DiaryReward.UNLIMITED, "the Fountain of Rune"),
    SHERLOCK("sherlock", ItemID.SEERS_HEADBAND_HARD,
        KANDARIN_EASY_REWARD, SEERS_SHERLOCK_TELEPORT, Use.ONCE, 0, 0, 1, DiaryReward.UNLIMITED, "Sherlock"),
    PISCATORIS("piscatoris", ItemID.WESTERN_BANNER_HARD,
        WESTERN_EASY_REWARD, WESTERN_PISC_TELEPORT, Use.ONCE, 0, 0, 1, DiaryReward.UNLIMITED, "Piscatoris Fishing Colony"),
    WOODLAND("woodland", ItemID.ZEAH_BLESSING_EASY,
        KOUREND_EASY_REWARD, ZEAH_BLESSING_WOODLAND_TELEPORT, Use.COUNT, 3, 5, DiaryReward.UNLIMITED, DiaryReward.UNLIMITED, "Kourend Woodland"),
    KARUULM("karuulm", ItemID.ZEAH_BLESSING_HARD,
        KOUREND_EASY_REWARD, ZEAH_BLESSING_BRIMSTONE_TELEPORT, Use.COUNT, 0, 0, 3, DiaryReward.UNLIMITED, "Mount Karuulm"),
    FIGHT_CAVES("fight_caves", ItemID.JAD_PET, "%d free Fight Caves resurrection available",
        KARAMJA_ELITE_REWARD, KARAMJA_FIGHTCAVE_RESSURECTION, Use.ONCE, 1),
    ZULRAH("zulrah", ItemID.SNAKEPET, "%d free Zulrah resurrection available",
        WESTERN_EASY_REWARD, ZULRAH_REVIVE, Use.ONCE, 0, 0, 0, 1),
    TEARS("tears", ItemID.TOG_BOWL, "Tears of Guthix is due. Speak to Juna to check eligibility",
        LUMBRIDGE_EASY_REWARD, -1, Use.WEEKLY, 0, 0, 1, 1);

    static final int UNLIMITED = -1;

    enum Use { ONCE, COUNT, WEEKLY }

    final String key;
    private static final int[] FALADOR_SHIELDS = {
        ItemID.FALADOR_SHIELD_EASY, ItemID.FALADOR_SHIELD_MEDIUM,
        ItemID.FALADOR_SHIELD_HARD, ItemID.FALADOR_SHIELD_ELITE
    };

    private final int itemId;
    final String description;
    private final Use use;
    final String destination;
    private final int firstTier;
    private final int usedVarbit;
    private final int[] limits;

    DiaryReward(String key, int itemId, String description, int firstTier, int usedVarbit, Use use, int... limits)
    {
        this(key, itemId, description, firstTier, usedVarbit, use, null, limits);
    }

    DiaryReward(String key, int itemId, int firstTier, int usedVarbit, Use use,
        int easy, int medium, int hard, int elite, String destination)
    {
        this(key, itemId, "%d teleports remaining to " + destination, firstTier, usedVarbit,
            use, destination, easy, medium, hard, elite);
    }

    DiaryReward(String key, int itemId, String description, int firstTier, int usedVarbit,
        Use use, String destination, int... limits)
    {
        this.key = key;
        this.itemId = itemId;
        this.description = description;
        this.firstTier = firstTier;
        this.usedVarbit = usedVarbit;
        this.use = use;
        this.destination = destination;
        this.limits = limits;
    }

    int iconItemId(Client client)
    {
        return this == PRAYER ? FALADOR_SHIELDS[Math.max(0, claimedTierIndex(client))] : itemId;
    }

    int limit(Client client)
    {
        int tier = claimedTierIndex(client);
        return tier < 0 ? 0 : limits[tier];
    }

    private int claimedTierIndex(Client client)
    {
        // The claimed reward flags for each diary are consecutive from easy to elite.
        for (int tier = limits.length - 1; tier >= 0; tier--)
        {
            if (client.getVarbitValue(firstTier + tier) != 0)
            {
                return tier;
            }
        }
        return -1;
    }

    int remaining(Client client, int limit)
    {
        int used = client.getVarbitValue(usedVarbit);
        // A one-time claim flag means the entire allowance was used.
        boolean alreadyClaimed = use == Use.ONCE && used != 0;
        return alreadyClaimed ? 0 : Math.max(0, limit - used);
    }
}
