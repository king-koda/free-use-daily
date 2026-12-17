# Free Use Daily

Free Use Daily is a RuneLite plugin that shows which recurring Old School RuneScape Achievement Diary rewards you can still claim or use. It runs on members worlds and lets you choose which rewards to track.

## Using the plugin

1. Enable **Free Use Daily** in RuneLite and open its settings.
2. Turn on the rewards you want to track. Each reward is opt-in.
3. Hover over an infobox for the reward details. Its icon shows the remaining quantity or uses where applicable.

Available daily rewards can also appear in game chat when you log in. Turn off **Login reminders** to keep the infoboxes without the chat messages. Subscribed teleports that become unlimited show **∞**. Enable **Hide infinite teleports** to hide those infoboxes.

## Tracked rewards

| Category | Rewards |
| --- | --- |
| Collections and exchanges | Lundail's catalytic runes, Wizard Cromperty's pure essence, Rantz's ogre arrows, Thirus's dynamite, Robin's slime and bonemeal, and the Flax keeper's bow string exchange |
| Purchases and banking | Zaff's battlestaff purchases and Kandarin's coal truck banking |
| Item abilities | Falador shield Prayer restores and Explorer's ring run energy restores and free alchemy casts |
| Teleports | Cabbage patch, Ardougne farm, Rellekka, Nardah, Ectofuntus slime pit, Fountain of Rune, Sherlock, Piscatoris Fishing Colony, Kourend Woodland, and Mount Karuulm |
| Resurrections | Fight Caves and Zulrah |
| Weekly reminder | Tears of Guthix with the Hard Lumbridge & Draynor Diary XP bonus |

The game supplies the daily claim and usage counters. Free Use Daily reads them on login and each game tick, so activity on another client is reflected once RuneLite receives the updated state. The daily infobox disappears when you use up the allowance and reappears when the game resets it. Reward quantities depend on your claimed diary tier. See the [OSRS Wiki Achievement Diary reward table](https://oldschool.runescape.wiki/w/Achievement_Diary/Rewards).

The Tears of Guthix reminder records the last visit Free Use Daily observed in RuneLite for your account profile. It prompts you to check with Juna seven UTC calendar days later, or when it has no visit date saved. A visit on mobile can leave that reminder stale. Juna confirms your current eligibility.

## Build and run locally

From the project root, use the included Gradle wrapper:

```sh
./gradlew build
./gradlew run
```

The build runs the tests and writes the plugin JAR to `build/libs/`. The run task starts RuneLite in developer mode with Free Use Daily loaded. The plugin targets Java 11 bytecode and builds against RuneLite 1.13.9 by default. Use `-PruneLiteVersion=<version>` to select another compatible RuneLite version.
