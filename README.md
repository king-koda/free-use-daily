# Free Use Daily

Free Use Daily is a RuneLite plugin for recurring Old School RuneScape Achievement Diary rewards. Enable the plugin, open its settings, and turn on the individual rewards you want to track.

Subscribed daily rewards show an item icon, remaining quantity, and hover instructions while available. The icon disappears when the game's claim or use counter is exhausted. Subscribed teleports that become unlimited show an ∞ badge. Turn on **Hide infinite teleports** to hide those infoboxes. Login reminders appear in game chat and can be switched off independently.

The weekly Tears of Guthix entry is for the hard Lumbridge & Draynor Diary XP bonus. It records visits observed while the plugin is enabled, per RuneLite account profile. Until it sees a visit, it prompts you to check with Juna. After seven UTC calendar days it reminds you to check again. Juna still applies the game's XP or quest-point requirement, and visits on another client may change eligibility.

## Development

Run `./gradlew build` to compile the plugin and create the JAR under `build/libs`. Run `./gradlew run` to launch RuneLite in developer mode with Free Use Daily loaded. The project targets Java 11 and defaults to RuneLite API 1.13.9. Use `-PruneLiteVersion=...` to build against another compatible version.

Reward quantities and unlocks are documented in the [OSRS Wiki Achievement Diary reward table](https://oldschool.runescape.wiki/w/Achievement_Diary/Rewards).
