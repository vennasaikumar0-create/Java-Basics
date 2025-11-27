package com.www.nt;

import java.util.Scanner;

public class Explicit {
	public static void main(String[] args) {
		int a = 10;
		double d = a;
		double b = 90;
		int c = (int) b;
		long l = 9898;
		int var = (int) l;
		double dub = 975.656464;
		float fl = (float) dub;
		short sh = (short) a;
		byte by = (byte) a;
		Integer intg=a;
		int abc=(Integer)intg;
		System.out.println(d);
		System.out.println(c);
		System.out.println((var));
		System.out.println(String.format("%.5f", dub));
		System.out.printf("%.4f", fl);
		System.out.println();
		System.out.println("Short is: " + sh);
		System.out.println("Byte is: " + by);
		System.out.println("int variable is :"+abc);
		System.out.println("Integer variable is "+intg);
		char ch='j';
		Character chara=ch;
		char h=(char) chara;
		System.out.println("Character is "+chara);
		System.out.println("char is "+h);
		automat();
		narrow();
		mixed();
		user();
	}
	
	public static void automat() {
		byte b=9;
		byte s=98;
		int bs=b+s;
		byte i=127;
		int bsi=b+s+i;
		System.out.println(bs);
		System.out.println(bsi);
	}
	public static void narrow() {
		double d=123.987;
		float f=(float)d;
		long l=(long) d;
		int i=(int)d;
		short s=(short)d;
		byte b=(byte)d;
		System.out.println(d);
		System.out.println(f);
		System.out.println(l);
		System.out.println(i);
		System.out.println(s);
		System.out.println(b);
	}
	public static void mixed() {
		int a = 5;
		double b = 6.2;
		float c = 3.4f;
		double d=a+b+c;
		System.out.println(d);
		System.out.println(a+b+c);

	}
	public static void user() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string ");
		String s=sc.next();
		try {
		int i=Integer.parseInt(s);
		Double in=Double.parseDouble(s);
		Float fl=Float.parseFloat(s);
		System.out.println(s);
		System.out.println(i);
		System.out.println(in);
		System.out.println(fl);
	 	sc.close();
	}
	catch(Exception e) {
		e.printStackTrace();
		System.out.println("❌ Invalid input! Please enter a numeric value only.");
	}
  }
}

