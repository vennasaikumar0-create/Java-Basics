package com.www.rays;

import java.util.Scanner;

public class Seating_Order {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size :");
		int size = sc.nextInt();
		String arr[] = new String[size];
		System.out.println("Enter the elements :");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.next();			 
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.print(i+" :"+arr[i]+" "); 
		}
		sc.close();
	} 

}



/*
 * String arr[]= {"sai", "jana", "ram", "sandy", "chandu"}; for(int
 * i=0;i<arr.length;i++ ) { //String s=arr[i];
 * System.out.print((i+1)+" :"+arr[i]+" "); }
 */
