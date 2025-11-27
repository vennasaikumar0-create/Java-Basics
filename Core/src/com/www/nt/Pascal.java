package com.www.nt;

import java.util.Scanner;

public class Pascal {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number :");
	System.out.println("\n");
	System.out.println("\n");
	System.out.println("\n");
	System.out.printf("Hello\n\nworld");
	System.out.println("\n");
	int n=sc.nextInt();
	sc.close();
	for(int i=0;i<n;i++) {
		for(int s=0;s<n-i;s++) {
			System.out.print("  ");
		}
		for(int j=0;j<=i;j++) {
			System.out.print("*   ");
		}
		System.out.println();
	}
	
	for(int i=0;i<n;i++) {
		for(int s=n;s>i;s--) {
		//for(int l=0;l<n-i;l++) {
			System.out.print("  ");
		}
		int num=1;
		for(int j=0;j<=i;j++) {
			System.out.print(num+"   ");
			num=num *(i-j)/(j+1);
		}
		System.out.println();
	}
	System.out.println();
	System.out.println();
	for(int i=n;i>=0;i--) {
		for(int s=0;s<n-i;s++) {
			System.out.print("  ");
		}
		for(int j=0;j<=i;j++) {
			System.out.print("*   ");
		}
		System.out.println();
	}
	System.out.println();
	System.out.println();
	for(int i=n;i>=0;i--) {
	for(int s=0;s<n-i;s++) {
		System.out.print("  ");
	}
	int num=1;
	for(int j=0;j<=i;j++) {
		num=num * (i-j)+(j+1);
		System.out.print(num+"   "); 
	}
	System.out.println();
}
	
}
}
