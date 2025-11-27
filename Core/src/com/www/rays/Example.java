package com.www.rays;

import java.util.Arrays;
import java.util.Scanner;

public class Example {
	public static void main(String[] args) {
		int arr[]= {9,0,10,8,2,3,7,4,6,5,12,323,43,53};
		for(int j=0;j<arr.length-1;j++) {
			for(int i=0;i<arr.length-1-j;i++) {
			int temp=0;
			if(arr[i]<arr[i+1]) {
				temp=arr[i];
				arr[i]=arr[i+1];
				arr[i+1]=temp;
			}
		  }
		}
			System.out.println("Descending Order: " + Arrays.toString(arr));
			System.out.println(arr[1]);
			for(int j=0;j<arr.length-1;j++) {
				for(int i=0;i<arr.length-1-j;i++) {
				int temp=0;
				if(arr[i]>arr[i+1]) {
					temp=arr[i];	//swapping of i and i+1
					arr[i]=arr[i+1];
					arr[i+1]=temp;
				}
			  }
			}
				System.out.println("Ascending Order: " + Arrays.toString(arr));
				System.out.println(arr[arr.length-2]);	
	}}