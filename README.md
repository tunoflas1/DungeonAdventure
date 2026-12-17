# Dungeon Adventure

Choose a Warrior or a Mage, fight through four rooms and defeat the Dungeon Lord. This is a single-player, turn-based Java console game. The Mage can finish the first fight quickly with Fireball, but the next room restores health and leaves mana unchanged. Saving that spell for the last room can make the difference between a win and a loss.

## Project links

- [Project repository](https://github.com/tunoflas1/DungeonAdventure)
- [Project report](Dungeon_Adventure_Report.pdf)
- The demo video link is pending.

## Run the game

Use a JDK with `java` and `javac` on your PATH. The game runs on Java 8 and Java 21. It uses only `java.io`, `java.lang` and `java.util`. There are no external dependencies.

### IntelliJ IDEA

1. Open the project folder and select a JDK as the project SDK.
2. If IntelliJ has not detected the source folder, right-click `src` and choose **Mark Directory as → Sources Root**.
3. Open [Main.java](src/Main.java) and run `Main.main()`. Enter your choices in the Run console.

### Terminal

Open a terminal in the project folder. Create the `out` directory once with `mkdir out`, then run the following commands.

```sh
javac -encoding UTF-8 -d out -sourcepath src src/Main.java
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" -cp out Main
```

Use a UTF-8 terminal for the health and mana bars. If the terminal displays escape sequences, set the `NO_COLOR` environment variable before launching the game.

## How to play

Enter a name, choose a class and press Enter after each choice. The player acts first. A surviving enemy responds after each successful action. An invalid choice or an unavailable action lets you try again without losing a turn.

| Class | Starting HP | Normal attack | Special ability |
| --- | ---: | ---: | --- |
| Warrior | 100 | 18 | Power Strike deals 28 damage. Attack normally or drink a potion to recharge it. |
| Mage | 75 | 14 | Fireball deals 34 damage and costs 20 of the 60 mana available for the entire run. |

| Key | Action |
| --- | --- |
| `1` | Attack the enemy. |
| `2` | Use your class ability. |
| `3` | Drink one of two potions to recover up to 60 HP. |
| `Y` or `N` | At the end of a run, play again with a new character or exit. |

The **Goblin** deals 10 damage per hit. The **Healing Fountain** restores up to 30 HP automatically. The **Skeleton Guard** blocks 2 damage per hit. The **Dungeon Lord** deals 16 damage on ordinary attacks and 26 on every third attack.

Each defeated enemy earns 100 points. A victory also earns one point per remaining HP. A defeat keeps the points already earned.

### Reproduce the 333-point victory

Choose the Mage with `2`. Enter each digit separately and press Enter after it. The fountain needs no input.

| Encounter | Choices | HP after the encounter | Mana left |
| --- | --- | ---: | ---: |
| Goblin | `1 1 1 1` | 45 | 60 |
| Healing Fountain | Automatic | 75 | 60 |
| Skeleton Guard | `1 1 1 1 3 1 1` | 49 | 60 |
| Dungeon Lord | `2 2 3 2 1` | 33 | 0 |

The last potion restores 58 HP just before Heavy Strike. A final normal attack removes the last 8 HP from the Dungeon Lord.

## Source layout

- [Main](src/Main.java) starts the application. [Game](src/Game.java) handles the rooms, combat, score and replay.
- [Character](src/model/Character.java) manages health and defines the attack method. [Player](src/model/Player.java) shares potion use between the Warrior and the Mage.
- The [model classes](src/model/) implement the heroes and enemies. The Skeleton overrides damage handling to apply armor.
- [InputHelper](src/util/InputHelper.java) checks names, menu choices and replay answers.
