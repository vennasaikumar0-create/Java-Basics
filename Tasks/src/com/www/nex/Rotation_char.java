package com.www.nex;

import java.util.Scanner;

public class Rotation_char {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string :");// abcdef,efabcd
		String s = sc.next();
		System.out.println("Enter the Kth rotation :");
		int k = sc.nextInt();
		
		int len = s.length();
		k = k % len;
		String res = "";
		
		for (int i = len - k; i < len; i++) {
			res+= s.charAt(i);//normalizes large rotation values
		}
		for (int i = 0; i < len - k; i++) {
			res+= s.charAt(i);
			}
		System.out.print(res);

		sc.close();
	}
}




		/*
		 * Scanner sc = new Scanner(System.in);
		 * System.out.println("Enter the string :"); String s = sc.next();
		 * System.out.println("Enter the Kth rotation :"); int k = sc.nextInt();
		 * sc.nextLine(); String res = ""; int len = s.length(); String end =
		 * s.substring(len - k); String start = s.substring(0, len - k); res = end +
		 * start; System.out.println(res); sc.close();
		 */

		
