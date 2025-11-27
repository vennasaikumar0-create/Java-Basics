package com.www.nt;

import java.util.Scanner;

class Halow {
	public void triangle(int n) {

		for (int i = 1; i <= n; i++) {
			for (int s = i; s < n; s++) {
				System.out.print(" ");
			}
			for (int j = 1; j <= i; j++) {
				if (j == 1 || j == i || i == n) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}

class Invert {
	public void method(int n) {
		for (int i = n; i > 0; i--) {
			for (int s = n; s > i; s--) {
				System.out.print(" ");
			}
			for (int j = 1; j <= i; j++) {
				if (j == 1 || j == i || i == n) {
					System.out.print("* ");
				} else
					System.out.print("  ");
			}
			System.out.println();
		}
	}
}

public class Hallow_Triangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the rows:");
		int n = sc.nextInt();
		Halow hal = new Halow();
		hal.triangle(n);
		Invert in = new Invert();
		in.method(n);
		sc.close();
	}
}