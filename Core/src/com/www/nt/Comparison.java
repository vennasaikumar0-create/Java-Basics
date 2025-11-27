package com.www.nt;

public class Comparison {
	public static void main(String[] args) {
		String s1 = "Java"; 
		String s2 = new String("Java"); 
		String s3="JAvA";
		s3=s3.toLowerCase();
		System.out.println("equals :"+s1.equals(s2)); // for values 
		System.out.println("== :"+s1 == s2); //for references
		System.out.println("equalsIgnoreCase :"+s1.equalsIgnoreCase("va"));//for values without cases 
		System.out.println("equalsIgnoreCase :"+s1.equalsIgnoreCase(s3));//ignore case and compare."
	}

}
