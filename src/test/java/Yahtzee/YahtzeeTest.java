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
    void testConstructorInitializesValidDice() {
        for (int die = 1; die <= 5; die++) {
            int val = yahtzee.getADie(die);
            assertTrue(val >= 1 && val <= 6, "Initial die value should be between 1 and 6.");
        }
        assertNotNull(yahtzee.showDice(), "Dice display should not be null after initialization.");
    }

    @Test
    void testSetAndGetDice() {
        int[] values = {1, 2, 3, 4, 5};
        yahtzee.setDice(values);
        for (int i = 0; i < values.length; i++) {
            assertEquals(values[i], yahtzee.getADie(i + 1), "Dice values should use 1-based indexing (1-5).");
        }

        // TODO: Add tests to verify:
        // - Calling setDice() with a second, completely different set of dice
        //   updates getADie() for every die (1 through 5).
    }

    @Test
    void testRollAllDiceInRange() {
        yahtzee.rollAllDice();
        for (int die = 1; die <= 5; die++) {
            int val = yahtzee.getADie(die);
            assertTrue(val >= 1 && val <= 6, "Rolled die value should be between 1 and 6.");
        }
    }

    @Test
    void testRollADieInRange() {
        int dieNumber = 3;
        yahtzee.rollADie(dieNumber);
        int val = yahtzee.getADie(dieNumber);
        assertTrue(val >= 1 && val <= 6, "Re-rolled die value should be between 1 and 6.");

        // TODO: Add tests to verify:
        // - Re-rolling die 1 and die 5 (boundary indices) keeps them in range 1-6.
        // - Re-rolling a single die does NOT alter the values of the other 4 dice
        //   (hint: call setDice() first, roll one die, then check the other four).
    }

    @Test
    void testShowDiceFormat() {
        yahtzee.setDice(new int[]{2, 5, 2, 3, 6});
        String diceDisplay = yahtzee.showDice();
        assertTrue(diceDisplay.contains("Dice"), "Dice display should contain header 'Dice'.");
        assertTrue(diceDisplay.contains("Face"), "Dice display should contain header 'Face'.");

        // TODO: Add tests to verify:
        // - showDice() reflects the actual dice values set by setDice()
        //   (e.g., check after calling setDice() with a new array).
    }

    @Test
    void testShowCountsReflectsSetDice() {
        yahtzee.setDice(new int[]{1, 2, 2, 4, 5});
        String countsDisplay = yahtzee.showCounts();
        assertTrue(countsDisplay.contains("Number of 1s rolled: 1"));
        assertTrue(countsDisplay.contains("Number of 2s rolled: 2"));
        assertTrue(countsDisplay.contains("Number of 3s rolled: 0"));
        assertTrue(countsDisplay.contains("Number of 6s rolled: 0"));

        // TODO: Add tests to verify:
        // - All 6 lines ("Number of 1s rolled: ..." through "Number of 6s rolled: ...")
        //   are accurate for a roll with three or more matching dice (e.g., a Yahtzee or Full House).
        // - Calling setDice() a second time updates counts cleanly (no leftover counts from the previous roll).
    }

    @Test
    void testUpperSection() {
        yahtzee.setDice(new int[]{1, 2, 2, 3, 3});
        assertEquals(1, yahtzee.getScoreOnes());
        assertEquals(4, yahtzee.getScoreTwos());
        assertEquals(6, yahtzee.getScoreThrees());

        // TODO: Add tests to verify:
        // - getScoreFours(), getScoreFives(), and getScoreSixes() with multiple matching dice.
        // - Every upper section category returns 0 when none of that face appear in the roll.
        // - All five dice matching the target face (e.g., five 6s -> 30 for Sixes).
    }

    @Test
    void testLowerSection() {
        yahtzee.setDice(new int[]{1, 1, 1, 2, 2});
        assertEquals(7, yahtzee.getScoreThreeOfAKind());
        assertEquals(0, yahtzee.getScoreFourOfAKind());
        assertEquals(25, yahtzee.getScoreFullHouse());

        yahtzee.setDice(new int[]{1, 2, 3, 4, 5});
        assertEquals(30, yahtzee.getScoreSmallStraight());
        assertEquals(40, yahtzee.getScoreLargeStraight());
        assertEquals(15, yahtzee.getScoreChance());

        yahtzee.setDice(new int[]{6, 6, 6, 6, 6});
        assertEquals(50, yahtzee.getScoreYahtzee());

        // TODO: Add separate @Test methods below for these edge cases:
        //
        // 1. Three of a Kind & Four of a Kind ("at least" + sum-all-dice rules):
        //    - Full house or 4-of-a-kind still scores as Three of a Kind (sum of all 5 dice).
        //    - Yahtzee scores as both Three of a Kind and Four of a Kind (sum of all 5 dice).
        //    - Two pairs (e.g., {2, 2, 4, 4, 6}) returns 0 for both Three and Four of a Kind.
        
        // 2. Full House:
        //    - Valid Full House in unsorted/non-grouped order (e.g., {5, 3, 5, 3, 5} -> 25).
        //    - Three of a kind without a pair (e.g., {2, 2, 2, 3, 4} -> 0).
        //    - Five of a kind / Yahtzee (e.g., {4, 4, 4, 4, 4}) -> check against the assignment ruleset.
        
        // 3. Small Straight:
        //    - All three 4-consecutive windows: 1-2-3-4, 2-3-4-5, and 3-4-5-6 (with a non-consecutive 5th die).
        //    - Small straight containing a duplicate die (e.g., {2, 4, 3, 4, 5} -> 30).
        //    - Unsorted small straight (e.g., {4, 1, 3, 6, 2} -> 30).
        //    - Near-miss with a gap (e.g., {1, 2, 3, 5, 6} -> 0).
        //    - Large straight also qualifies for Small Straight (30).
        
        // 4. Large Straight:
        //    - Both valid windows: {1, 2, 3, 4, 5} and {2, 3, 4, 5, 6} -> 40.
        //    - Unsorted large straight (e.g., {5, 2, 4, 1, 3} -> 40).
        //    - Small straight only (e.g., {1, 2, 3, 4, 6} and {1, 2, 2, 3, 4}) -> 0.
        
        // 5. Chance & Yahtzee:
        //    - Chance on minimum roll ({1, 1, 1, 1, 1} -> 5) and maximum roll ({6, 6, 6, 6, 6} -> 30).
        //    - Yahtzee on a 4-of-a-kind (e.g., {3, 3, 3, 3, 5} -> 0).
    }

    @Test
    void testGetScoreCardContainsCategories() {
        String scoreCard = yahtzee.getScoreCard();
        assertNotNull(scoreCard);
        assertTrue(scoreCard.contains("Ones"));
        assertTrue(scoreCard.contains("Sixes"));
        assertTrue(scoreCard.contains("Three of a Kind"));
        assertTrue(scoreCard.contains("Yahtzee"));

        // TODO: Add tests to verify:
        // - All 13 category labels appear in getScoreCard().
        // - After calling setDice(), getScoreCard() reflects the updated scores for those dice.
    }

    @Test
    void testCustomEdgeCase() {
       // Identify one edge case not already listed in a TODO stub above
       // add code to test this edge case here
    }
}
