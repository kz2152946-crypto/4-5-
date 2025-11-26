package org.misis.tp.ikn.laba5.observer;

import org.misis.tp.ikn.laba4.scoreboard.PlayerProfile;
import org.misis.tp.ikn.laba4.scoreboard.PlayerProfileRepository;

public class GameUpdaterEventListener implements GameEventListener {

    private final PlayerProfileRepository playerProfileRepository;

    public GameUpdaterEventListener(PlayerProfileRepository playerProfileRepository) {
        this.playerProfileRepository = playerProfileRepository;
    }

    @Override
    public void update(GameEvent event, PlayerProfile playerProfile) {
        if (event == GameEvent.GAME_OVER) {
            // при поражении сбрасываем счет
            playerProfileRepository.updateHighScore(playerProfile.getName(), 0);
        }
    }

}