package model;

public class Goblin extends Character {
    public Goblin() {
        super("Goblin", 45, 10);
    }

    @Override
    public void attack(Character target) {
        hit(target, "stabs");
    }
}
