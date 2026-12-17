import model.Boss;
import model.Character;
import model.Goblin;
import model.Mage;
import model.Player;
import model.Skeleton;
import model.Warrior;
import util.InputHelper;

public class Game {
    private static final int ROOM_COUNT = 4;
    private static final boolean USE_COLOR = System.getenv("NO_COLOR") == null;
    private static final int GOLD = 93;
    private static final int CYAN = 96;
    private static final int GREEN = 92;
    private static final int RED = 91;
    private static final int PURPLE = 95;
    private static final int BLUE = 94;
    private static final int GRAY = 90;

    private static final String GOBLIN_ART =
            "                          .-\"\"\"\"\"\"\"-.\n"
            + "                     /\\__/  \\     /  \\__/\\\n"
            + "                     \\   |  (o) (o)  |   /\n"
            + "                      '--|     ^     |--'\n"
            + "                          \\  v---v  /\n"
            + "                           '-------'";

    private static final String SKELETON_ART =
            "                              .-----.\n"
            + "                        /\\   /       \\\n"
            + "                        ||  | (o) (o) |\n"
            + "                        ||   \\   ^   /\n"
            + "                       =++=   |[===]|\n"
            + "                        ||  __'-----'__\n"
            + "                        () /___/ | \\___\\";

    private static final String BOSS_ART =
            "                         /\\    /\\    /\\\n"
            + "                         \\ \\__/  \\__/ /\n"
            + "                          |____<>____|\n"
            + "                         /|  \\    /  |\\\n"
            + "                        / |  o    o  | \\\n"
            + "                       /__|    /\\    |__\\\n"
            + "                           \\__/  \\__/";

    private final InputHelper input = new InputHelper(System.in);
    private Player player;
    private int score;

    public void start() {
        do {
            playGame();
        } while (input.readYesNo(color(GOLD, "\n  Play again? (Y/N) > ")));
        System.out.println("  Thanks for playing!");
    }

    private void playGame() {
        showTitle();
        String name = input.readName(color(GOLD, "  Enter your name > "));
        System.out.println(color(GOLD, "\n  Choose your class"));
        System.out.println(color(CYAN, "  [1] Warrior") + "    100 HP");
        System.out.println("      Power Strike deals 28 damage every other turn.");
        System.out.println(color(PURPLE, "  [2] Mage") + "        75 HP  /  " + Mage.MAX_MANA + " mana");
        System.out.println("      Fireball deals 34 damage for 20 mana.\n");
        int choice = input.readInt(color(GOLD, "  Choice > "), 1, 2);
        player = choice == 1 ? new Warrior(name) : new Mage(name);
        score = 0;
        System.out.println(color(GREEN, "  Each health potion restores up to " + Player.POTION_HEAL + " HP."));

        for (int room = 1; room <= ROOM_COUNT && player.isAlive(); room++) {
            playRoom(room);
        }

        if (player.isAlive()) {
            showBanner("VICTORY", GREEN);
            System.out.println("  You escaped the dungeon, " + player.getName() + "!");
            System.out.println("  Remaining HP bonus: " + player.getHp());
            score += player.getHp();
        } else {
            showBanner("DEFEAT", RED);
            System.out.println("  " + player.getName() + " fell in battle.");
        }
        System.out.println(color(GOLD, "  Total score: " + score));
    }

    private void playRoom(int room) {
        showBanner("Room " + room + " / " + ROOM_COUNT, GOLD);
        switch (room) {
            case 1:
                System.out.println(color(GREEN, GOBLIN_ART));
                battle(new Goblin());
                break;
            case 2:
                System.out.println(color(CYAN, "  Healing Fountain"));
                int restored = player.heal(30);
                System.out.println(color(GREEN, "  You drink from the fountain and recover " + restored + " HP."));
                break;
            case 3:
                System.out.println(color(CYAN, SKELETON_ART));
                System.out.println("  The Skeleton Guard's armor blocks 2 damage per hit.");
                battle(new Skeleton());
                break;
            case 4:
                System.out.println(color(RED, BOSS_ART));
                System.out.println(color(RED, "  The Dungeon Lord uses Heavy Strike every third turn."));
                battle(new Boss());
                break;
        }
    }

    private void battle(Character enemy) {
        while (player.isAlive() && enemy.isAlive()) {
            showBattleMenu(enemy);

            if (!takePlayerTurn(enemy)) {
                continue;
            }
            if (enemy.isAlive()) {
                System.out.print(color(RED, "  \u25c0 "));
                enemy.attack(player);
            }
        }

        if (!enemy.isAlive()) {
            score += 100;
            System.out.println(color(GOLD, "  " + enemy.getName() + " defeated! +100 points"));
        }
    }

    private boolean takePlayerTurn(Character enemy) {
        int choice = input.readInt(color(GOLD, "  Choice > "), 1, 3);
        System.out.print(color(CYAN, "  \u25b6 "));
        switch (choice) {
            case 1:
                player.attack(enemy);
                return true;
            case 2:
                return player.useSpecial(enemy);
            default:
                return player.usePotion();
        }
    }

    private void showTitle() {
        System.out.println(color(GOLD, "                      |>                 |>"));
        System.out.println(color(CYAN, "                   _ _|_ _            _ _|_ _\n"
                + "                  | |_| |_|__________| |_| |_|\n"
                + "                  |   +   |   ____   |   +   |\n"
                + "                  |       |  /    \\  |       |\n"
                + "                  |_______|_|      |_|_______|"));
        showBanner("DUNGEON ADVENTURE", GOLD);
        System.out.println("              Defeat the Dungeon Lord to escape.\n");
    }

    private void showBanner(String title, int shade) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < (54 - title.length()) / 2; i++) {
            line.append('\u2500');
        }
        String edge = color(GRAY, line.toString());
        System.out.println("\n  " + edge + color(shade, " \u25c6 " + title + " \u25c6 ") + edge);
    }

    private void showBattleMenu(Character enemy) {
        System.out.println();
        System.out.println(color(CYAN, "  YOU  ") + healthBar(player) + "  " + player);
        if (player.getMaxMana() > 0) {
            int mana = player.getMana();
            int maxMana = player.getMaxMana();
            System.out.println(color(BLUE, "  MANA ") + bar(mana, maxMana, BLUE)
                    + "  " + mana + "/" + maxMana + " MP");
        }
        System.out.println(color(RED, "  FOE  ") + healthBar(enemy) + "  " + enemy);
        System.out.println();
        System.out.println(color(CYAN, "  [1] Attack") + color(PURPLE, "   [2] " + player.getSpecialLabel())
                + color(GREEN, "   [3] Health Potion (" + player.getPotions() + ")"));
    }

    private String healthBar(Character character) {
        int hp = character.getHp();
        int maxHp = character.getMaxHp();
        int shade = GREEN;
        if (hp * 4 <= maxHp) {
            shade = RED;
        } else if (hp * 2 <= maxHp) {
            shade = GOLD;
        }

        return bar(hp, maxHp, shade);
    }

    private String bar(int value, int maximum, int shade) {
        int width = 18;
        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < width; i++) {
            bar.append(i * maximum < value * width ? '\u2588' : '\u2591');
        }
        return color(shade, bar.toString());
    }

    private String color(int shade, String text) {
        if (!USE_COLOR) {
            return text;
        }
        return "\033[" + shade + "m" + text + "\033[0m";
    }
}
