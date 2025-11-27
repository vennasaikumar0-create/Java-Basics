package com.www.nex;
import java.util.Scanner;
public class First_Cap {
	public static void capitalise(String s) {
		String result="";
		String []sarr=s.split(" ");
		for(int i=0;i<sarr.length;i++) {
			String word=sarr[i];
			String first=word.substring(0,1).toUpperCase();
			String rest=word.substring(1);
			result+=first.concat(rest).concat(" ");
			//result+=first+rest+" ";
		}
		System.out.println(result.trim());	
}
	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String :");//this is java training
		String s=sc.nextLine();
		capitalise(s);
		sc.close();	
	}  
}
