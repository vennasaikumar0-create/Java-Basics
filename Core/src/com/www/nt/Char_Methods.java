package com.www.nt;
public class Char_Methods {
	    public static void main(String[] args) {
	        Character ch = 'A';
	        char ch1 = 'y';
	        System.out.println(ch.charValue());
	        System.out.println(ch.compareTo(ch1));
	        System.out.println(Character.isLetter(ch)); // true
	        System.out.println(Character.isDigit(ch));  // false
	        System.out.println(Character.isUpperCase(ch)); // true
	        System.out.println(Character.toLowerCase(ch)); // 'a'
	        System.out.println(Character.getNumericValue('9')); // 9
	    }
}

