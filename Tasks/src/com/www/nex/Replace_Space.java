package com.www.nex;

import java.util.Scanner;

public class Replace_Space {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String :");
		String s=sc.nextLine();
		int n=s.length();
		String result="";
		for(int i=0;i<n;i++) {
			char ch=s.charAt(i);
			if(ch==32) {
				result+="%20";
			}
			else {
				result+=ch;
			}			
		}
		System.out.println(result);
		sc.close();
	}

}
