package com.www.nt;
public class Unary {
	public static void main(String[] args) {
		int a = 10;
		System.out.println("Original value of a: " + a);//10
		
		System.out.println("Post-increment (a++): " + (a++)); //10
		System.out.println("After post-increment, a = " + a); //11
		
		System.out.println("Pre-increment (++a): " + (++a));  //12
		
		System.out.println("Post-decrement (a--): " + (a--)); //12
		System.out.println("After post-decrement, a = " + a); //11
		
		System.out.println("Pre-decrement (--a): " + (--a));  //10
		
		boolean bool = true;
		System.out.println("Logical NOT (!flag): " + (!bool));
	}
}
