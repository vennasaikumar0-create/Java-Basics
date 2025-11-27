package com.www.nt;

import java.util.Scanner;

public class Tables {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the table :");
		int table = sc.nextInt();
		System.out.println("Enter the Range :");
		int range = sc.nextInt();
		for (int i = 1; i <= range; i++) {
			System.out.println(table + " * " + i + " = " + table * i);
		}
		sc.close();
	}

}
