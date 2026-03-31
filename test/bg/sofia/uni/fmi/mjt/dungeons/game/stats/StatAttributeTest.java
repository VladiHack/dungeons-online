package bg.sofia.uni.fmi.mjt.dungeons.game.stats;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StatAttributeTest {

    @Test
    void zeroAllowed_shouldAllowZeroMax_whenMaxIsZero() {
        StatAttribute attr = StatAttribute.zeroAllowed(0);

        assertEquals(0, attr.getCurrent(), "Expected current to be zero");
    }

    @Test
    void increase_shouldIncreaseCurrent_whenBelowMax() {
        StatAttribute attr = new StatAttribute(10);
        attr.decrease(5);

        attr.increase(3);

        assertEquals(8, attr.getCurrent(), "Expected current to increase by amount");
    }

    @Test
    void increase_shouldNotExceedMax_whenAmountIsTooLarge() {
        StatAttribute attr = new StatAttribute(10);
        attr.decrease(2);

        attr.increase(10);

        assertEquals(10, attr.getCurrent(), "Expected current not to exceed max");
    }

    @Test
    void increase_shouldThrow_whenAmountIsNegative() {
        StatAttribute attr = new StatAttribute(5);

        assertThrows(
                IllegalArgumentException.class,
                () -> attr.increase(-1),
                "Expected exception when increase amount is negative"
        );
    }

    @Test
    void decrease_shouldDecreaseCurrent_whenAboveZero() {
        StatAttribute attr = new StatAttribute(10);

        attr.decrease(3);

        assertEquals(7, attr.getCurrent(), "Expected current to decrease by amount");
    }

    @Test
    void decrease_shouldNotGoBelowZero_whenAmountIsTooLarge() {
        StatAttribute attr = new StatAttribute(10);

        attr.decrease(50);

        assertEquals(0, attr.getCurrent(), "Expected current not to go below zero");
    }

    @Test
    void decrease_shouldThrow_whenAmountIsNegative() {
        StatAttribute attr = new StatAttribute(5);

        assertThrows(
                IllegalArgumentException.class,
                () -> attr.decrease(-3),
                "Expected exception when decrease amount is negative"
        );
    }

    @Test
    void isEmpty_shouldReturnTrue_whenCurrentIsZero() {
        StatAttribute attr = new StatAttribute(5);
        attr.decrease(5);

        assertTrue(attr.isEmpty(), "Expected attribute to be empty when current is zero");
    }

    @Test
    void increaseMax_shouldIncreaseBothMaxAndCurrent() {
        StatAttribute attr = new StatAttribute(10);

        attr.increaseMax(5);

        assertEquals(15, attr.getCurrent(), "Expected current to increase with max");
    }

    @Test
    void increaseMax_shouldThrow_whenAmountIsNegative() {
        StatAttribute attr = new StatAttribute(5);

        assertThrows(
                IllegalArgumentException.class,
                () -> attr.increaseMax(-2),
                "Expected exception when increaseMax amount is negative"
        );
    }

    @Test
    void restoreToMax_shouldSetCurrentToMax() {
        StatAttribute attr = new StatAttribute(10);
        attr.decrease(7);

        attr.restoreToMax();

        assertEquals(10, attr.getCurrent(), "Expected current to be restored to max");
    }
}
