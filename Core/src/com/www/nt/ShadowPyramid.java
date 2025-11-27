package com.www.nt;

import java.util.Scanner;
class Pyram{
	public void shadow(int n) {
		for(int i=n;i>0;i--) {
			for(int s=0;s<n-i;s++) {
				System.out.print("  ");
			}
			for(int j=0;j!=(i*2)-1;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for(int a=2;a<=n;a++) {
			for(int b=0;b<n-a;b++){
				System.out.print("  ");
			}
			for(int c=1;c<=(a*2)-1;c++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
public class ShadowPyramid {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println(("Enter the rows:"));
	int n=sc.nextInt();
	Pyram py=new Pyram();
	py.shadow(n);
	sc.close();
}
}
