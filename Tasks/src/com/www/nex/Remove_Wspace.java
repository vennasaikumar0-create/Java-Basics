package com.www.nex;

import java.util.Scanner;

public class Remove_Wspace {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the string :");
	String s=sc.nextLine();
	String res="";	
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		if(ch!=32||ch!=' ') {//32 ascii code space ' '
			
		res+=ch;
		}
	}
		System.out.print(res);
	sc.close();
	
}}