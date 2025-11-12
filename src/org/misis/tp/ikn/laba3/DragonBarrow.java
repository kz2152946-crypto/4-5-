package org.misis.tp.ikn.laba3;

public class DragonBarrow extends Location {

    public static final String NAME = "логово дракона";

    @Override
    protected Enemy spawnEnemy() {
        return new Dragon();
    }

    @Override
    public String getLocationName() {
        return NAME;
    }

}