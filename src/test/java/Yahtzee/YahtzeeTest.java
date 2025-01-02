package Yahtzee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class YahtzeeTest {
    private Yahtzee yahtzee;

    @BeforeEach
    void setUp() {
        yahtzee = new Yahtzee();
    }

    @Test
    void testConstructorInitializesDiceAndCounts() {
        String diceDisplay = yahtzee.showDice();
        assertNotNull(diceDisplay, "Dice display should not be null after initialization.");
    }

    @Test
    void testRollAllDice() {
        String initialDiceDisplay = yahtzee.showDice();
        yahtzee.rollAllDice();
        String updatedDiceDisplay = yahtzee.showDice();
        assertNotEquals(initialDiceDisplay, updatedDiceDisplay, "Rolling all dice should change their values.");
    }

    @Test
    void testRollADie() {
        int dieNumber = 3;
        int initialDieValue = yahtzee.getADie(dieNumber);
        yahtzee.rollADie(dieNumber);
        int updatedDieValue = yahtzee.getADie(dieNumber);
        assertNotEquals(initialDieValue, updatedDieValue, "Rolling a specific die should change its value.");
    }

    @Test
    void testSetDice() {
        int[] values = {1, 2, 3, 4, 5};
        yahtzee.setDice(values);
        for (int i = 0; i < values.length; i++) {
            assertEquals(values[i], yahtzee.getADie(i + 1), "The dice values should be set correctly.");
        }
    }

    @Test
    void testShowDice() {
        String diceDisplay = yahtzee.showDice();
        assertTrue(diceDisplay.contains("Dice"), "Dice display should contain header 'Dice'.");
        assertTrue(diceDisplay.contains("Face"), "Dice display should contain header 'Face'.");
    }

    @Test
    void testUpdateCountsAndShowCounts() {
        int[] values = {1, 2, 3, 4, 5};
        yahtzee.setDice(values);
        String countsDisplay = yahtzee.showCounts();
        assertTrue(countsDisplay.contains("Number of 1s rolled: 1"), "Counts should include 1 occurrence of 1.");
        assertTrue(countsDisplay.contains("Number of 2s rolled: 1"), "Counts should include 1 occurrence of 2.");
    }

    // @Test
    // Uncomment this code and make the method public if you need to test it
    // void testCountUp() {
    //     int[] values = {1, 2, 2, 4, 5};
    //     yahtzee.setDice(values);
    //     assertEquals(1, yahtzee.countUp(1), "Count for value 1 should be 1.");
    //     assertEquals(2, yahtzee.countUp(2), "Count for value 2 should be 2.");
    // }

    @Test
    void testUpperSectionScoring() {
        int[] values = {1, 2, 2, 3, 3};
        yahtzee.setDice(values);
        assertEquals(1, yahtzee.getScoreOnes(), "Score for Ones should be 1.");
        assertEquals(4, yahtzee.getScoreTwos(), "Score for Twos should be 4.");
        assertEquals(6, yahtzee.getScoreThrees(), "Score for Threes should be 6.");
    }

    @Test
    void testLowerSectionScoring() {
        int[] values = {1, 1, 1, 2, 2};
        yahtzee.setDice(values);
        assertEquals(7, yahtzee.getScoreThreeOfAKind(), "Score for Three of a Kind should be 7.");
        assertEquals(0, yahtzee.getScoreFourOfAKind(), "Score for Four of a Kind should be 0.");
        assertEquals(25, yahtzee.getScoreFullHouse(), "Score for Full House should be 25.");

        int[] straightValues = {1, 2, 3, 4, 5};
        yahtzee.setDice(straightValues);
        assertEquals(30, yahtzee.getScoreSmallStraight(), "Score for Small Straight should be 30.");
        assertEquals(40, yahtzee.getScoreLargeStraight(), "Score for Large Straight should be 40.");
    }

    @Test
    void testChanceScoring() {
        int[] values = {1, 2, 3, 4, 5};
        yahtzee.setDice(values);
        assertEquals(15, yahtzee.getScoreChance(), "Score for Chance should be 15.");
    }

    @Test
    void testYahtzeeScoring() {
        int[] yahtzeeValues = {6, 6, 6, 6, 6};
        yahtzee.setDice(yahtzeeValues);
        assertEquals(50, yahtzee.getScoreYahtzee(), "Score for Yahtzee should be 50.");
    }

    @Test
    void testGetScoreCard() {
        String scoreCard = yahtzee.getScoreCard();
        assertNotNull(scoreCard, "Score card should not be null.");
        assertTrue(scoreCard.contains("Ones"), "Score card should include 'Ones'.");
        assertTrue(scoreCard.contains("Three of a Kind"), "Score card should include 'Three of a Kind'.");
    }
}
