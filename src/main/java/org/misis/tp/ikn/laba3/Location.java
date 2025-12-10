package org.misis.tp.ikn.laba3;

public abstract class Location {

    GameLogger gameLogger = GameLogger.getInstance();

    // бизнес логика общая для всех локаций -
    // при попадании в нее появляется враг, которого необходимо победить
    public Enemy enterLocation(PlayableCharacter player) {
        gameLogger.log(String.format(
                "%s отправился в %s", player.getName(), getLocationName()
        ));

        Enemy enemy = spawnEnemy();
        gameLogger.log(String.format(
                "У %s на пути возникает %s, начинается бой!", player.getName(), enemy.getName()
        ));

        return enemy;
    }

    // создание врага делегируется подклассам для повышения гибкости
    protected abstract Enemy spawnEnemy();

    protected abstract String getLocationName();

}