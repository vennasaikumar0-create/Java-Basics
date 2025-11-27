package com.www.rays;

import java.util.Scanner;

public class Lowest_Num {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array :");
		int size = sc.nextInt();
		System.out.println("Enter " + size + " elements:");
		int ages[] = new int[size];
		for (int i = 0; i < size; i++) {
			ages[i] = sc.nextInt();
		}
		int lowest = ages[0];
		for (int i = 0; i < size; i++) {
			if (lowest > ages[i]) {
				lowest = ages[i];
			}
		}
		System.out.println(lowest);
		sc.close();

	}
}
