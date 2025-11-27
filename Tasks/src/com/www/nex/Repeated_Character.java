package com.www.nex;

import java.util.Scanner;

public class Repeated_Character {
	public static void main(String[] args) {
		/*
		 * Scanner sc=new Scanner(System.in);
		 * System.out.println("Enter the String :");//aaabbbcd String s=sc.next();
		 * String result=""; int count=1; for(int i=0;i<s.length()-1;i++) {
		 * if(s.charAt(i)==s.charAt(i+1)) {//where the i and i+1 are equal it wil count,
		 * !equal //then store the char and count count++; } else {
		 * result+=s.charAt(i)+String.valueOf(count); count=1; } }
		 * result+=s.charAt(s.length()-1)+String.valueOf(count);//for last character
		 * System.out.println(result); sc.close();
		 */
		String_Cmpression();}  
	public static void String_Cmpression(){
		
		String s="aaabbcd";
		String result="";
		int count=0;
		for(int i=0;i<s.length()-1;i++) {
			if(s.charAt(i)==s.charAt(i+1)) {
				count++;
			}
			else
			{
				result+=s.charAt(i)+String.valueOf(count);
				count=1;
			}
		}
		result+=s.charAt(s.length()-1)+String.valueOf(count);
		System.out.println(result);
		
	}
}