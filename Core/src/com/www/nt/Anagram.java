package com.www.nt;

import java.util.Arrays;

public class Anagram {
	static boolean areAnagram(char[] str1, char[] str2) {
		// Get lengths of both strings
		int n1 = str1.length;
		int n2 = str2.length;

		// If length of both strings is not
		// same, then they cannot be anagram
		if (n1 != n2)
			return false;

		// Sort both strings
		Arrays.sort(str1);
		Arrays.sort(str2);

		// Compare sorted strings
		for (int i = 0; i < n1; i++)
			if (str1[i] != str2[i])
				return false;

		return true;
	}

	// Driver Code
	public static void main(String args[]) {
		char str1[] = { 't', 'e', 's', 't' };
		char str2[] = { 't', 't', 'e', 's' };

		// Function Call
		if (areAnagram(str1, str2))
			System.out.println("The two strings are" + " anagram of each other");
		else
			System.out.println("The two strings are not" + " anagram of each other");
	}

	/*
	 * isLetter(char ch): Checks if the character is a letter. isDigit(char ch):
	 * Checks if the character is a digit. isLetterOrDigit(char ch): Checks if the
	 * character is a letter or digit. isWhitespace(char ch): Checks if the
	 * character is a whitespace. isUpperCase(char ch): Checks if the character is
	 * uppercase. isLowerCase(char ch): Checks if the character is lowercase.
	 * isAlphabetic(char ch): Checks if the character is alphabetic. isDefined(char
	 * ch): Checks if the character is defined in Unicode. 2. Character Conversion
	 * Methods These methods convert characters to different forms:
	 * 
	 * toUpperCase(char ch): Converts the character to uppercase. toLowerCase(char
	 * ch): Converts the character to lowercase. toTitleCase(char ch): Converts the
	 * character to title case (useful for certain Unicode characters). 3. Numeric
	 * and Unicode Methods These methods deal with numeric values and Unicode
	 * properties:
	 * 
	 * getNumericValue(char ch): Returns the numeric value of the character.
	 * getType(char ch): Returns the general category type of the character (e.g.,
	 * letter, digit, etc.). charCount(int codePoint): Determines the number of char
	 * values needed to represent a Unicode code point. isSurrogate(char ch): Checks
	 * if the character is a Unicode surrogate. 4. Miscellaneous Methods
	 * compare(char x, char y): Compares two characters. valueOf(char c): Returns a
	 * Character instance representing the specified char value.
	 * isHighSurrogate(char ch): Checks if the character is a high-surrogate code
	 * unit. isLowSurrogate(char ch): Checks if the character is a low-surrogate
	 * code unit. Example Usage Java
	 */
	
	public class CharacterExample {
	    
	    char ch='s';
	   
}}