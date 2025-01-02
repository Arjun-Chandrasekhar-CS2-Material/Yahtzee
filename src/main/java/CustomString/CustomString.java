package CustomString;


public interface CustomString 
{
    /*
     * Returns the char value at the specified index.
     *
     * @param index - the index of the char value.
     * @return the char value at the specified index of this string. The first char value is at index 0.
     * @throws CustomStringIndexOutOfBoundsException - if the index argument is negative or not less than the length of this string.
     */
    char charAt(int index);

    /*
     * Concatenates the specified string to the end of this string.
     *
     * String object is returned that represents a character sequence that is the concatenation of the character sequence represented by this String object and the character sequence represented by the argument string.
     *
     * @param str - the String that is concatenated to the end of this String.
     * @return a string that represents the concatenation of this object's characters followed by the string argument's characters.
     */
    CustomString concat(CustomString str);

    /*
     * Returns true if and only if this string contains the specified sequence of char values.
     *
     * @param s - the sequence to search for
     * @return true if this string contains s, false otherwise
     */
    boolean contains(CustomString str);

    /*
     * Compares this string to the specified object. 
     * The result is true if and only if the argument is not null and is a CustomString object that represents the same sequence of characters as this object.
     * 
     * @override equals in class Object
     * 
     * @param anObject - The object to compare this String against
     * 
     * @return true if the given object represents a String equivalent to this string, false otherwise
     */
    boolean equals(Object anObject);

    /*
     * Returns the index within this string of the first occurrence of the specified character. 
     * If a character with value ch occurs in the character sequence represented by this String object, then the index of the first such occurrence is returned.
     * If no such character occurs in this string, then -1 is returned.
     * 
     * @param ch - a character
     * 
     * @return the index of the first occurrence of the character in the character sequence represented by this object, or -1 if the character does not occur.
     */
    int indexOf(char ch);

    /*
     * Returns the index within this string of the first occurrence of the specified substring.
     * If the specified substring does not exist in this CustomString, then -1 is returned.
     * 
     * @param str - the substring to search for.
     * 
     * @return the index of the first occurrence of the specified substring, or -1 if there is no such occurrence.
     */
    int indexOf(CustomString str);

    /*
     * Returns the length of this string. The length is equal to the number of characters in the string.
     *
     * @return the length of the sequence of characters represented by this object.
     */
    int length();

    /*
     * Returns a string resulting from replacing all occurrences of oldChar in this string with newChar.
     *
     * @param oldChar - the old character.
     * @param newChar - the new character.
     * 
     * @return a string derived from this string by replacing every occurrence of oldChar with newChar.
     */
    CustomString replace(char oldChar, char newChar);

    /*
     * Returns a string that is a substring of this string. 
     * The substring begins with the character at the specified index and extends to the end of this string.
     *
     * @param beginIndex - the beginning index, inclusive.
     * 
     * @return the specified substring.
     * 
     * @throws CustomStringIndexOutOfBoundsException - if beginIndex is negative or larger than the length of this String object.
     */
    CustomString substring(int beginIndex);

    /*
     * Returns a string that is a substring of this string.
     * The substring begins at the specified beginIndex and extends to the character at index endIndex - 1.
     * Thus the length of the substring is endIndex-beginIndex.
     *
     * @param beginIndex - the beginning index, inclusive.
     * 
     * @return the specified substring.
     * 
     * @throws CustomStringIndexOutOfBoundsException - if beginIndex is negative or larger than the length of this String object.
     */
    CustomString substring(int beginIndex, int endIndex);
}
