package org.misis.tp.ikn.laba5.observer;

import org.misis.tp.ikn.laba4.scoreboard.PlayerProfile;

public class GameConsoleEventListener implements GameEventListener {

    @Override
    public void update(GameEvent event, PlayerProfile playerProfile) {
        System.out.printf(
                "В игре произошло событие: %s, для игрока %s%n",
                event,
                playerProfile.toString()
        );
    }

}