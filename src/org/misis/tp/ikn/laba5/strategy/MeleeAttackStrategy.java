package org.misis.tp.ikn.laba5.strategy;

import org.misis.tp.ikn.laba3.Enemy;
import org.misis.tp.ikn.laba3.GameLogger;

public class MeleeAttackStrategy implements AttackStrategy {

    @Override
    public void execute(Enemy enemy) {
        GameLogger.getInstance().log("Компаньон атакует в ближнем бою!");
        enemy.takeDamage(10);
    }

}