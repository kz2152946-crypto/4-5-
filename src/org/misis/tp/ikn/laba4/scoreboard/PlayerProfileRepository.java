package org.misis.tp.ikn.laba4.scoreboard;

public interface PlayerProfileRepository {

    PlayerProfile getProfile(String name);

    void updateHighScore(String name, int score);

}