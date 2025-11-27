package com.www.rays;

import java.util.Scanner;

public class Skip_Neg {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size :");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the " + size + " elements: ");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		// int arr[]= {2,-5,6,-6,-2,-63,-322,6,546,0,864};
		for (int i = 0; i < arr.length; i++) {
			int n = arr[i];
			if (n < 0) {
				continue;
			}
			if (n == 0) {
				break;

			}
			System.out.print(n + " ");
		}
		sc.close();
	}
}