package org.misis.tp.ikn.laba4;

public class Forest extends Location {

    public static final String NAME = "мистический лес";

    @Override
    protected Enemy spawnEnemy() {
        return new Goblin();
    }

    @Override
    protected String getLocationName() {
        return NAME;
    }

}