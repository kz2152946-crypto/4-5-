package org.misis.tp.ikn.laba4;

public class Robe implements Armor {

    private float defense;
    private final GameLogger logger;

    public Robe() {
        this.logger = GameLogger.getInstance();
        this.defense = 0.1f;
    }

    @Override
    public float getDefense() {
        return defense;
    }

    @Override
    public void use() {
        logger.log("Роба блокирует немного урона");
    }

}