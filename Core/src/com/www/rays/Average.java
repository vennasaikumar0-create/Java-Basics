package com.www.rays;

import java.util.Scanner;

public class Average {
	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		  System.out.println("Enter the Size of an array :"); 
		  int size=sc.nextInt();
		  int arr[]=new int[size];
		 
		//int arr[]= {9,0,10,8,2,3,7,4,6,5,12,323,43,53};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			sum+=arr[i];
		}
		System.out.println(sum+" Sum");
		int avg=sum/arr.length;
		System.out.println("average :"+avg);
		sc.close();
	}

}
