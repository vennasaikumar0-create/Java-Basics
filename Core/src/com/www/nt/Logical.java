package com.www.nt;

public class Logical {
	public static void main(String[] args) {
		int a = 10, b = 20;
		
		System.out.println("(a < b) && (a > 5): " + ((a < b) && (a > 5)));  // true
		System.out.println("(a > b) || (a == 10): " + ((a > b) || (a == 10))); // true
		System.out.println("!(a == b): " + (!(a == b))); // true
	}
}
