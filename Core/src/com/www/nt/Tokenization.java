package com.www.nt;

import java.util.Arrays;

public class Tokenization {
	public static void main(String[] args) {
		String fruits = "apple,ban,ana,ora,nge";
		String[] list = fruits.split(",");
		for (String fruit : list) {
			System.out.println(fruit);
		}
		String s = "Welcome to the world of my java";
		String[] sarr = s.split(" ");
		for (String arr : sarr) {
			System.out.println(arr);
		}
		//String sentence=”this is java training”; 
		String sentence="this is java training";

		String[] tokens=sentence.split("t");
		System.out.println(Arrays.toString(tokens));

	}
}
