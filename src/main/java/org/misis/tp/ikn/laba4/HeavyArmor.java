package org.misis.tp.ikn.laba4;

public class HeavyArmor implements Armor {

    private float defense;
    private final GameLogger logger;

    public HeavyArmor() {
        this.logger = GameLogger.getInstance();
        this.defense = 0.3f;
    }

    @Override
    public float getDefense() {
        return defense;
    }

    @Override
    public void use() {
        logger.log("Тяжелая броня блокирует значительную часть урона");
    }

}