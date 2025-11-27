package com.www.nt;

import java.util.Scanner;

public class Palindrome {
	public static void check_Pal(String s) {
		s=s.toLowerCase();
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev+=s.charAt(i);
			}
		System.out.println(rev);
		if(s.equals(rev))
		System.out.println(rev+" is a palindrome ");
		else
			System.out.println("It is not a palindrome :");
		}
	public static void method() {
		
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string :");
		String s=sc.next();
		check_Pal(s);
		sc.close();
	}

}
