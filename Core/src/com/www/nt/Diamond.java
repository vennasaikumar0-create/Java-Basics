package com.www.nt;

import java.util.Scanner;

public class Diamond {
	public static void main(String[] args) {
		
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number :");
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
	for(int i=n;i>=0;i--) {
		for(int s=0;s<n-i;s++) {
			System.out.print("  ");
		}
		for(int j=0;j<=i;j++) {
			System.out.print("*   ");
		}
		System.out.println();
	}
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
