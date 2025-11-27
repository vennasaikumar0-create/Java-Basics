package com.www.nt;

import java.util.Scanner;
public class Even_Length{
	public static void method(String s) {
		for(String w:s.split(" ")) {
			if(w.length()%2!=0) {
				System.out.println(w);
			}}
			
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the string :");
		String s=sc.nextLine();
		method(s);
		sc.close();
		
	
}}