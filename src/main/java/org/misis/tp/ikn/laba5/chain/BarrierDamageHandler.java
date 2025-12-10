package org.misis.tp.ikn.laba5.chain;

import org.misis.tp.ikn.laba3.GameLogger;

public class BarrierDamageHandler extends AbstractDamageHandler {

    private int barrierHealth;

    public BarrierDamageHandler(int barrierHealth) {
        this.barrierHealth = barrierHealth;
    }

    @Override
    public int handle(int incomingDamage) {
        if (barrierHealth == 0) {
            GameLogger.getInstance().log("Барьер персонажа не может заблокировать урон");
            return super.handle(incomingDamage);
        }

        GameLogger.getInstance().log(
                String.format("У персонажа есть барьер с прочностью %d", barrierHealth)
        );

        if (barrierHealth >= incomingDamage) {
            barrierHealth -= incomingDamage;
            GameLogger.getInstance().log("Барьер полностью поглотил урон");
            GameLogger.getInstance().log(String.format("Урон стал %s", 0));
            return super.handle(0);
        }

        incomingDamage = incomingDamage - barrierHealth;
        barrierHealth = 0;
        GameLogger.getInstance().log("Барьер персонажа был рассеян");
        GameLogger.getInstance().log(String.format("Урон стал %s", incomingDamage));
        return super.handle(incomingDamage);
    }

}