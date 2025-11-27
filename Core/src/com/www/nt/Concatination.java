package com.www.nt;
public class Concatination {
	public static void main(String[] args) {
		String first = "Hello"; 
		String second = "World";  
		System.out.println(first + " " + second);              // Hello World 
		System.out.println(first.concat(" ").concat(second));
		System.out.println("Concat"+"ination");
		System.out.println(first.concat(second));
		System.out.println(first.concat(" java ").concat(second));
	}
}