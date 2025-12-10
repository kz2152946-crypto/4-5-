package org.misis.tp.ikn.laba4;

public class LightArmor implements Armor {

    private float defense;
    private final GameLogger logger;

    public LightArmor() {
        this.logger = GameLogger.getInstance();
        this.defense = 0.2f;
    }

    @Override
    public float getDefense() {
        return defense;
    }

    @Override
    public void use() {
        logger.log("Легкая броня блокирует урон");
    }

}