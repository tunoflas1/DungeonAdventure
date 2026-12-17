package model;

public class Mage extends Player {
    public static final int MAX_MANA = 60;
    private static final int FIREBALL_COST = 20;
    private int mana = MAX_MANA;

    public Mage(String name) {
        super(name, 75, 14);
    }

    @Override
    public int getMana() {
        return mana;
    }

    @Override
    public int getMaxMana() {
        return MAX_MANA;
    }

    @Override
    public void attack(Character target) {
        hit(target, "strikes");
    }

    @Override
    public String getSpecialLabel() {
        return "Fireball (-" + FIREBALL_COST + " MP)";
    }

    @Override
    public boolean useSpecial(Character target) {
        if (mana < FIREBALL_COST) {
            System.out.println("You don't have enough mana for Fireball.");
            return false;
        }

        mana -= FIREBALL_COST;
        hit(target, "casts Fireball at", 34);
        return true;
    }
}
