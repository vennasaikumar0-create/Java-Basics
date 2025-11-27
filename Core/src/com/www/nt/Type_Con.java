package com.www.nt;
//Write a Java program to convert an integer value to double and print both before and after conversion.
public class Type_Con {
	public static void main(String[] args) {
		int a=89;
		Integer i=780;
		double d=(double) a;
		double db=(double)i;
		System.out.println("Before Conversion Integer value is :"+i);
		System.out.println("After Conversion :"+db);
		System.out.println("before Conversion int value :"+a);
		System.out.println("After Convresion :"+d);
		double le=6780.98;
		int b=(int) le;
		Integer c=(int)le;
		System.out.println("After conversion to int :"+c);
		System.out.println("after conversion of double to int :"+b);
		char ch='A';
		int t=(int) ch;
		int n=90;
		char chr=(char) n;
		int nt=122;
		Character cr=(char) nt;
		int ic=(int) cr;
		System.out.println("Before Conversion of char :"+ch);
		System.out.println("After Conversion of char to int :"+t);
		System.out.println("Before Conversion of int :"+n);
		System.out.println("After Conversion of int to char :"+chr);
		System.out.println("before Conversion of int :"+nt);
		System.out.println("Before Conversion of char :"+cr);
		System.out.println("After Conversion of char to int :"+ic);
	}
	

}
