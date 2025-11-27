package com.www.nt;

public class Data_Types {

public static void main(String[] args) {
	byte b=10;
	short s=20;
	int a=40;
	long l=899898;
	float f=558.86866f;
	double d=5335.6556655d;
	char c='a';
	boolean bool=false;
	
	  System.out.println("byte is :"+b); System.out.println("short is :"+s);
	  System.out.println("integer is :"+a); System.out.println("long is :"+l);
	  System.out.println("______________"); System.out.printf("%.4f", f);
	  System.out.println("double is :"+d); System.out.println("character is :"+c);
	  System.out.println("boolean is "+bool);
	  System.out.println();
	  System.out.println(String.format("%.3f", d));
	  System.out.printf("%.4f", d); 
	
	}
}
