package org.misis.tp.ikn.laba5.chain;

import org.misis.tp.ikn.laba3.GameLogger;

public class BuffDebuffDamageHandler extends AbstractDamageHandler {

    private final float multiplier;

    public BuffDebuffDamageHandler(float multiplier) {
        this.multiplier = multiplier;
    }

    @Override
    public int handle(int incomingDamage) {
        GameLogger.getInstance().log(
                String.format("На персонажа наложен эффект который модифицирует урон в %s раз!", multiplier)
        );

        incomingDamage = Math.round(incomingDamage * multiplier);

        GameLogger.getInstance().log(String.format("Урон стал %s", incomingDamage));
        return super.handle(incomingDamage);
    }

}