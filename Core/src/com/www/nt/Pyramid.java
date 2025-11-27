package com.www.nt;

import java.util.Scanner;

class Test{
	public void method(int n) {
				for(int i=1;i<=n;i++) {
			for(int s=0;s<n-i;s++) {
				System.out.print("  ");
			}
			for(int j=0;j<(i*2)-1;j++) {
				System.out.print("* ");
			}			
	}
}
public class Pyramid {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the rows:");
	int n=sc.nextInt();
	Test t=new Test();
	t.method(n);
	sc.close();
}
}
}
