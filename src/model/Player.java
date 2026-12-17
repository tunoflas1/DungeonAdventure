package model;

public abstract class Player extends Character {
    public static final int POTION_HEAL = 60;
    private int potions = 2;

    protected Player(String name, int maxHp, int attackPower) {
        super(name, maxHp, attackPower);
    }

    public int getPotions() {
        return potions;
    }

    public int getMana() {
        return 0;
    }

    public int getMaxMana() {
        return 0;
    }

    public boolean usePotion() {
        if (potions == 0) {
            System.out.println("You have no health potions left.");
            return false;
        }
        if (getHp() == getMaxHp()) {
            System.out.println("You are already at full health.");
            return false;
        }

        potions--;
        int restored = heal(POTION_HEAL);
        System.out.println("You drink a potion and recover " + restored + " HP.");
        return true;
    }

    public abstract String getSpecialLabel();

    public abstract boolean useSpecial(Character target);
}
