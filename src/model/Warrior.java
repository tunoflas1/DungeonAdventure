package model;

public class Warrior extends Player {
    private boolean powerStrikeReady = true;

    public Warrior(String name) {
        super(name, 100, 18);
    }

    @Override
    public void attack(Character target) {
        hit(target, "slashes");
        powerStrikeReady = true;
    }

    @Override
    public String getSpecialLabel() {
        return powerStrikeReady ? "Power Strike" : "Power Strike (next turn)";
    }

    @Override
    public boolean useSpecial(Character target) {
        if (!powerStrikeReady) {
            System.out.println("Power Strike needs one turn to recharge.");
            return false;
        }

        hit(target, "uses Power Strike on", 28);
        powerStrikeReady = false;
        return true;
    }

    @Override
    public boolean usePotion() {
        if (!super.usePotion()) {
            return false;
        }
        powerStrikeReady = true;
        return true;
    }
}
