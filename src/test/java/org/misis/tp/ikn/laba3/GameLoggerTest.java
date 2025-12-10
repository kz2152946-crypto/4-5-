package org.misis.tp.ikn.laba3;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class GameLoggerTest {

    @Test
    public void getInstanceTest() {
        GameLogger firstInstance = GameLogger.getInstance();
        GameLogger secondInstance = GameLogger.getInstance();

        int firstInstanceIdent = System.identityHashCode(firstInstance);
        int secondInstanceIdent = System.identityHashCode(secondInstance);

        Assertions.assertEquals(firstInstanceIdent, secondInstanceIdent);
    }
}
