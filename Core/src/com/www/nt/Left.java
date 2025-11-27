package com.www.nt;

import java.util.Scanner;
class Pat{
	public void method1(int num) {
		for(int i=1;i<=num;i++) {
			for(int s=1;s<=num-i;s++) {
				System.out.print("  ");
			}
			for(int j=1;j<=i;j++) {
			System.out.print("* ");
		}
		System.out.println();
		}
	}
	public void method2(int n) {
		for(int i=n-1;i>0;i--) {
			for(int s=0;s<n-i;s++) {
				System.out.print("  ");
			}
			for(int j=0;j<i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}

public class Left {
public static void main(String[] args) {
	Scanner sc=new Scanner (System.in);
	System.out.println("Enter the rows:");
	int num=sc.nextInt();
	Pat pat=new Pat();
	pat.method1(num);
	pat.method2(num);
	sc.close();
 }
}
/*
 
        * 
      * * 
    * * * 
  * * * * 
* * * * * 
 
 */