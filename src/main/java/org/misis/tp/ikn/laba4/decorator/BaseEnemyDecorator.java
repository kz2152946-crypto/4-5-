package org.misis.tp.ikn.laba4.decorator;

import org.misis.tp.ikn.laba3.GameLogger;
import org.misis.tp.ikn.laba3.Enemy;
import org.misis.tp.ikn.laba3.PlayableCharacter;

public class BaseEnemyDecorator extends Enemy {

    // оборачиваемый объект, может быть как конкретным врагом, так и другим декоратором
    private final Enemy wrapee;

    protected final GameLogger logger;

    public BaseEnemyDecorator(Enemy wrapee) {
        this.wrapee = wrapee;
        this.logger = GameLogger.getInstance();
    }

    // все методы абстрактного класса перезаписываются -
    // их поведение берется из другого объекта;
    // при этом в абстрактном декораторе новое поведение не добавляется, он
    // лишь определяет структуру компоновки объектов
    @Override
    public String getName() {
        return wrapee.getName();
    }

    @Override
    public int getHealth() {
        return wrapee.getHealth();
    }

    @Override
    public boolean isAlive() {
        return wrapee.isAlive();
    }

    @Override
    public void takeDamage(int damage) {
        wrapee.takeDamage(damage);
    }

    @Override
    public void attack(PlayableCharacter player) {
        wrapee.attack(player);
    }

}