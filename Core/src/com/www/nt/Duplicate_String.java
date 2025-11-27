package com.www.nt;

import java.util.Scanner;

public class Duplicate_String {
	public void duplicate(String str) {
		str.toCharArray();
		
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the String:");
	String str=sc.nextLine();
	Duplicate_String ds=new Duplicate_String();
	ds.duplicate(str);
	sc.close();
	
}
}
