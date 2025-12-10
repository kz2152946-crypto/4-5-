package org.misis.tp.ikn.laba5.observer;

import org.misis.tp.ikn.laba4.scoreboard.PlayerProfile;

public interface GameEventListener {

    void update(GameEvent event, PlayerProfile playerProfile);

}