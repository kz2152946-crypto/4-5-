package org.misis.tp.ikn.laba3;

public class Sword implements Weapon {

    private int damage;
    private final GameLogger logger;

    public Sword() {
        this.damage = 20;
        this.logger = GameLogger.getInstance();
    }

    @Override
    public int getDamage() {
        return damage;
    }

    @Override
    public void use() {
        logger.log("Удар мечом!");
    }

}