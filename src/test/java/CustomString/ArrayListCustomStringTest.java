package CustomString;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

class ArrayListCustomStringTest {

    @Test
    void testDefaultConstructor() {
        ArrayListCustomString customString = new ArrayListCustomString();
        assertEquals(0, customString.length(), "Expected length to be 0 for an empty string");
    }

    @Test
    void testParameterizedConstructorWithCharArray() {
        char[] charsArray = {'H', 'e', 'l', 'l', 'o'};
        ArrayList<Character> chars = new ArrayList<Character>();
        for(char ch : charsArray)
        {
            chars.add(ch);
        }
        ArrayListCustomString customString = new ArrayListCustomString(chars);
        assertEquals(5, customString.length(), "Expected length to be 5 for the input char array");
    }

    @Test
    void testParameterizedConstructorWithString() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        assertEquals(5, customString.length(), "Expected length to be 5 for the input string");
    }

    @Test
    void testCharAtValidIndex() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        assertEquals('H', customString.charAt(0), "Expected 'H' at index 0");
        assertEquals('o', customString.charAt(4), "Expected 'o' at index 4");
    }

    @Test
    void testCharAtInvalidIndex() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        assertThrows(CustomStringIndexOutOfBoundsException.class, () -> customString.charAt(5),
                "Expected exception for index out of bounds");
        assertThrows(CustomStringIndexOutOfBoundsException.class, () -> customString.charAt(-1),
                "Expected exception for negative index");
    }

    @Test
    void testConcat() {
        ArrayListCustomString customString1 = new ArrayListCustomString("Hello");
        ArrayListCustomString customString2 = new ArrayListCustomString("World");
        ArrayListCustomString result = (ArrayListCustomString) customString1.concat(customString2);
        assertEquals(10, result.length(), "Expected concatenated length of 'Hello' + 'World'");
    }

    @Test
    void testContainsTrue() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        assertTrue(customString.contains(new ArrayListCustomString("ell")), "Expected 'Hello' to contain 'ell'");
    }

    @Test
    void testContainsFalse() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        assertFalse(customString.contains(new ArrayListCustomString("world")), "Expected 'Hello' not to contain 'world'");
    }

    @Test
    void testEqualsTrue() {
        ArrayListCustomString customString1 = new ArrayListCustomString("Hello");
        ArrayListCustomString customString2 = new ArrayListCustomString("Hello");
        assertTrue(customString1.equals(customString2), "Expected 'Hello' to equal 'Hello'");
    }

    @Test
    void testEqualsFalse() {
        ArrayListCustomString customString1 = new ArrayListCustomString("Hello");
        ArrayListCustomString customString2 = new ArrayListCustomString("World");
        assertFalse(customString1.equals(customString2), "Expected 'Hello' not to equal 'World'");
    }

    @Test
    void testIndexOfCharFound() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        assertEquals(1, customString.indexOf('e'), "Expected index of 'e' to be 1");
    }

    @Test
    void testIndexOfCharNotFound() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        assertEquals(-1, customString.indexOf('x'), "Expected index of 'x' to be -1");
    }

    @Test
    void testIndexOfSubstringFound() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        ArrayListCustomString substring = new ArrayListCustomString("ell");
        assertEquals(1, customString.indexOf(substring), "Expected substring 'ell' to start at index 1");
    }

    @Test
    void testIndexOfSubstringNotFound() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        ArrayListCustomString substring = new ArrayListCustomString("xyz");
        assertEquals(-1, customString.indexOf(substring), "Expected substring 'xyz' not to be found");
    }

    @Test
    void testLength() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        assertEquals(5, customString.length(), "Expected length to be 5 for 'Hello'");
    }

    @Test
    void testReplaceChar() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        CustomString replacedString = customString.replace('l', 'z');
        assertEquals("Hezzo", replacedString.toString(), "Expected 'Hello' to become 'Hezzo' after replacing 'l' with 'z'");
    }

    @Test
    void testSubstringSingleArgument() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        CustomString substring = customString.substring(2);
        assertEquals("llo", substring.toString(), "Expected substring from index 2 to be 'llo'");
    }

    @Test
    void testSubstringTwoArguments() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        CustomString substring = customString.substring(1, 4);
        assertEquals("ell", substring.toString(), "Expected substring from index 1 to 3 to be 'ell'");
    }

    @Test
    void testSubstringInvalidIndex() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello");
        assertThrows(CustomStringIndexOutOfBoundsException.class, () -> customString.substring(6),
                "Expected exception for out of bounds index in substring");
        assertThrows(CustomStringIndexOutOfBoundsException.class, () -> customString.substring(-1),
                "Expected exception for negative index in substring");
    }

    @Test
    void testEmptyString() {
        ArrayListCustomString customString = new ArrayListCustomString("");
        assertEquals(0, customString.length(), "Expected length to be 0 for empty string");
    }

    @Test
    void testStringWithSpaces() {
        ArrayListCustomString customString = new ArrayListCustomString("Hello World");
        assertEquals(11, customString.length(), "Expected length to be 11 for 'Hello World'");
    }

    // Test custom exception when index out of bounds
    @Test
    void testCustomStringIndexOutOfBoundsException() {
        ArrayListCustomString customString = new ArrayListCustomString("Test");
        assertThrows(CustomStringIndexOutOfBoundsException.class, () -> customString.charAt(5),
                "Expected exception for index out of bounds when accessing character");
    }
}