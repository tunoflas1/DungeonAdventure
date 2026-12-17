package model;

public abstract class Character {
    private final String name;
    private final int maxHp;
    private final int attackPower;
    private int hp;

    protected Character(String name, int maxHp, int attackPower) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.attackPower = attackPower;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public int takeDamage(int amount) {
        int damage = Math.min(hp, Math.max(0, amount));
        hp -= damage;
        return damage;
    }

    public int heal(int amount) {
        int restored = Math.min(maxHp - hp, Math.max(0, amount));
        hp += restored;
        return restored;
    }

    public abstract void attack(Character target);

    protected void hit(Character target, String action) {
        hit(target, action, attackPower);
    }

    protected void hit(Character target, String action, int power) {
        int damage = target.takeDamage(power);
        System.out.println(name + " " + action + " " + target.name + " for " + damage + " damage.");
    }

    @Override
    public String toString() {
        return name + " (" + hp + "/" + maxHp + " HP)";
    }
}
