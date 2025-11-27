package com.www.nt;
public class String_Con {
	public static void main(String[] args) {
		String s = "Conversions";
		System.out.println("charArray :");
		char[] ch = s.toCharArray();
		for (int i = 0; i < ch.length; i++) {
			System.out.print(ch[i] + " ");
		}
		System.out.println();
		System.out.println("Reverse charArray :");
		for (int i = s.length() - 1; i >= 0; i--) {
			System.out.print(ch[i]);
		}
		System.out.println();
		System.out.println("byteArray :");
		byte[] b = s.getBytes();
		for (byte ab : b) {
			System.out.print(ab + " ");
		}
		System.out.println();
		char[] carray = { 'H', 'e', 'l', 'l', 'o' };
		String str1 = new String(carray);
		System.out.println("CharArray to String :" + str1);
		int num = 12345;
		String numStr = String.valueOf(num);
		System.out.println("Number to String :" + numStr);
		String upper = s.toUpperCase();
		System.out.println("toUpperCase :" + upper);
		String lower = s.toLowerCase();
		System.out.println("toLowerCase :" + lower);
	}
}
