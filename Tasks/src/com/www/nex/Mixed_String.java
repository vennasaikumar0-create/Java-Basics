package com.www.nex;

import java.util.Scanner;

public class Mixed_String {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String :");//abc123xyz45
		String s=sc.next();
		String digit="";
		for(int i=0;i<s.length();i++) {
			char ch= s.charAt(i);
			
			  /*if(Character.isDigit(ch)) { 
				  digit+=ch; 
				  System.out.println(digit);
				  }*/		 
			if(ch>='0'&&ch<='9') {
				digit+=ch;
			}
		}
		System.out.println(digit);
		sc.close();
	}
}
