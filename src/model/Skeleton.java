package model;

public class Skeleton extends Character {
    private static final int ARMOR = 2;

    public Skeleton() {
        super("Skeleton Guard", 65, 13);
    }

    @Override
    public void attack(Character target) {
        hit(target, "slashes");
    }

    @Override
    public int takeDamage(int amount) {
        return super.takeDamage(amount > ARMOR ? amount - ARMOR : 0);
    }
}
