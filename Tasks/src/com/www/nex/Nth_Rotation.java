package com.www.nex;
import java.util.Scanner;
public class Nth_Rotation {

	public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the string :"); // example: abcdef
	        String s = sc.next();
	        System.out.println("Enter the Kth rotation :");
	        int k = sc.nextInt();

	        int len = s.length();
	        k = k % len; // handle k > length
	        String result = "";

	        // Step 1: take last k characters
	        for (int i = len - k; i < len; i++) {
	            result += s.charAt(i);
	        }

	        // Step 2: take remaining first part
	        for (int i = 0; i < len - k; i++) {
	            result += s.charAt(i);
	        }

	        System.out.println("Rotated string: " + result);

	        sc.close();
	    }
	}


