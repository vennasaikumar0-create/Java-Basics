package com.www.nex;

public class Predict {
	public static void main(String[] args) {
		method1();
		method2();
		//method3();
		method4();
		method5();
	}
	public static void method1() {
		String s = "Java";
		s.concat(" Programming");
		System.out.println(s);
	}
	public static void method2() {
		String input= "Mr John Smith";
		String s="";
		for(int i=0;i<input.length();i++) {
			char ch=input.charAt(i);
			if(ch==' ') {
				s=s+"%20";				
			}
			else {
				s=s+ch;
			}				
		}
		System.out.println(s);		
	}
	public static void method3() {
	String s = "Hello World";
	char ch = s.charAt(11);
	System.out.println(ch);
	}
	public static void method4() {
	StringBuilder sb = new StringBuilder("Hello");
	sb.append(" World");
	System.out.println(sb);
	}
	public static void method5() {
	String s = "Programming";
	System.out.println(s.substring(3,7));
		}
	}