package org.misis.tp.ikn.laba5.strategy;

import org.misis.tp.ikn.laba3.Enemy;
import org.misis.tp.ikn.laba3.GameLogger;

public class RangedAttackStrategy implements AttackStrategy {

    @Override
    public void execute(Enemy enemy) {
        GameLogger.getInstance().log("Компаньон атакует издалека!");
        enemy.takeDamage(7);
    }

}