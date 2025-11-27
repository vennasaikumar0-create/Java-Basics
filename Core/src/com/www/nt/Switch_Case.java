package com.www.nt;

import java.util.Scanner;

public class Switch_Case {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the day value :");
		int day=sc.nextInt();
		switch(day) {
		case 1 :
			System.out.println("Sunday ");
			break;
		case 2:
			System.out.println("Monday");
			break;
		case 3:
			System.out.println("Tueday");
			break;
		case 4:
			System.out.println("Wednesday");
			break;
		case 5:
			System.out.println("Thursday");
			break;
		case 6:
			System.out.println("Friday");
			break;
		case 7:
			System.out.println("Saturday");
			break;
		default :
			System.out.println("Holiday");
		}
		sc.close();
		System.out.println("+++++++++++++++++");
	System.out.println(2250+300+125+75+(45*30)+1000);
	System.out.println((30*22)+(122*22));
}

}
