 package com.www.nt;

import java.util.Scanner;
class Tune{
	public void method(int n) {
		for(int i=n;i>0;i--) {
			for(int s=0;s<n-i;s++) {
				System.out.print("  ");
			}
			for(int j=0;j!=(2*i)-1;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
	}
}
public class InvertedPyramid {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the rows:");
	int n=sc.nextInt();
	Tune t =new Tune();
	t.method(n);
	sc.close();	
}
}
