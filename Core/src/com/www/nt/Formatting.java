package com.www.nt;
public class Formatting {
	public static void main(String[] args) {
		String name = "Sai"; 
		float age = 23.3456f; 
		double d=1234.5678909876;
		System.out.printf("name: %s, age:%f\n", name, age); 
		System.out.println(String.format("name: %s, age:%.0f\n", name, age)); 
		System.out.println(String.format("%.3f",age ));
		System.out.printf("%.4f",age);
		System.out.println();
		System.out.printf("double d:"+"%.5f",d);
	}
}
