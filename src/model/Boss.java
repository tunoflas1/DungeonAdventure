package model;

public class Boss extends Character {
    private int turns;

    public Boss() {
        super("Dungeon Lord", 110, 16);
    }

    @Override
    public void attack(Character target) {
        turns++;
        if (turns % 3 == 0) {
            hit(target, "uses Heavy Strike on", 26);
        } else {
            hit(target, "hits");
        }
    }
}
