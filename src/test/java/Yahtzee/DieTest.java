package Yahtzee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashSet;
import java.util.Set;

class DieTest {

    private Die die;

    @BeforeEach
    void setUp() {
        die = new Die();
    }

    @Test
    void testConstructorInitializesDieWithValidValue() {
        int value = die.getValue();
        assertTrue(value >= 1 && value <= 6, "Die value should be between 1 and 6 after initialization.");
    }

    @Test
    void testRollGeneratesValueBetweenOneAndSix() {
        for (int i = 0; i < 100; i++) { // Test multiple rolls for randomness
            die.roll();
            int value = die.getValue();
            assertTrue(value >= 1 && value <= 6, "Die roll should generate a value between 1 and 6.");
        }
    }

    @Test
    void testSetValueSetsValidValue() {
        for (int i = 1; i <= 6; i++) {
            die.setValue(i);
            assertEquals(i, die.getValue(), "Die value should match the value set.");
        }
    }
}
