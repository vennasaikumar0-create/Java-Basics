package com.www.nt;

import java.util.Scanner;
class Pattern{
	public void method(int n) {
		for(int i=0;i<n;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print(" * ");
			}
			System.out.println();
		}
	}
}
public class Right {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the rows:");
		int n=sc.nextInt();
		Pattern pt=new Pattern();
		pt.method(n);
		sc.close();
	}

}
/*
* 
*  * 
*  *  * 
*  *  *  * 
*  *  *  *  * 
*/