package com.www.nt;

public class Bitwise {
	public static void main(String[] args) {
		int a = 56;  // 0101 in binary
		int b = 3;  // 0011 in binary
		int c=8;
		
		  System.out.println("a & b : " + (a & b)); System.out.println("a | b : " + (a
		  | b)); System.out.println("b | a : "+(b | a));
		  System.out.println("a | c : "+(a| c)); System.out.println("c | b : "+( c|b));
		  System.out.println("a ^ b : " + (a ^ b)); System.out.println("~a : " +
		  (~-a)); System.out.println(~-9); System.out.println("a << 1 : " + (a << 1));
		  System.out.println("a >> 1 : " + (a >> 1)); System.out.println("~c : " +
		  (~c)); System.out.println("c << 1 : " + (c << 1));
		  System.out.println("c >> 1 : " + (c >> 1));
		 
		System.out.println(a<<1);//a=5--5*2=10
		System.out.println(a<<2);//5*2^2=20
		System.out.println(a<<3);
		System.out.println(a<<4);//5*2^3=40
		System.out.println(a>>1);//2
		System.out.println(a>>2);//1
		System.out.println(a>>3);//0
		System.out.println(a>>4);
	}
}
