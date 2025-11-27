package com.www.nex;

import java.util.Arrays;
import java.util.Scanner;

public class  Class_A {
	public static void main(String[] args) {
		/*
		 * Scanner sc=new Scanner(System.in); System.out.println("Enter the string :");
		 * String s=sc.nextLine(); String store=""; int max=0; String []
		 * word=s.split(" "); int n=word.length; for(int i=0;i<n;i++) { int count=0;
		 * for(int j=0;j<n;j++) { if(word[i].equals(word[j])) { count++; } }
		 * if(count>max) { max=count; store=word[i]; } }
		 */
			//System.out.println(store);// fog app bal cat app dog egg app goa
			method();
		
	}
	public static void method() {
		int arr[]= {9,8,6,4,3,2,4,1,0};
		for(int i=0;i<arr.length;i++) {
			Arrays.sort(arr);
		System.out.println(arr[i]);
		}
		System.out.println(Arrays.toString(arr));
		
	}
}
		