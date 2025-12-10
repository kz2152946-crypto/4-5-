package org.misis.tp.ikn.laba5.chain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DamageHandlerChainTest {

    @Test
    @DisplayName("Барьер полностью поглощает урон")
    void barrierFullyAbsorbsDamage() {
        DamageHandler handler = new BarrierDamageHandler(50);

        int incomingDamage = 20;
        int actual = handler.handle(incomingDamage);

        assertEquals(0, actual);
    }
}
