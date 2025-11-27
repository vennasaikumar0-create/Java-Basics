package com.www.nt;

import java.util.Scanner;

public class Loops {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int i=scan.nextInt();
	while(i<10) {
		System.out.println(i);
		i++;
	}
	scan.close();
 }
}
