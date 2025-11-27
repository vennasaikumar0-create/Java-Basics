package com.www.nt;

import java.util.Scanner;

class Check{
	public void  method(int n) {
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(" * ");
			}
			System.out.println();
		}
	}
}
public class Square {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter thre rows:");
		int n=sc.nextInt();
		Check ch=new Check();
		ch.method(n);
		sc.close();
		
				
		
	}

}
