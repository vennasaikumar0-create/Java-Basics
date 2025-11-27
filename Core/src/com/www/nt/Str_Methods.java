package com.www.nt;
public class Str_Methods {
	public static void main(String[] args) {
		String s="Nexanoratechaba   1";
		String str="tech";
		String t="tech";
		System.out.println("s= :"+s);		
		System.out.println("charAt :"+s.charAt(0));
		System.out.println("charAt :"+s.charAt(6));
		System.out.println("concat :"+s.concat("dfgfd"));
		System.out.println("indexof :"+s.indexOf(str));
		System.out.println("indexof :"+str.indexOf(s));//-1
		System.out.println("contains :"+s.contains(str));
		System.out.println("contains :"+s.contains("Nex"));
		System.out.println("contentEquals :"+t.contentEquals(s));
		System.out.println("contentEquals :"+t.contentEquals(str));
		System.out.println("endswith :"+s.endsWith("tech"));
		System.out.println("endswith"+s.endsWith(t));
		System.out.println("equalsIgnoreCase :"+t.equalsIgnoreCase(str));
		System.out.println("equalsIgnoreCase :"+t.equalsIgnoreCase("tECh"));
		System.out.println("s.index of :"+s.indexOf(1, 2, 4));
		System.out.println("spaces :"+s.indent(28));
		System.out.println("index of :"+s.indexOf(0));
		System.out.println("index of :"+s.indexOf(str));
		System.out.println("last index :"+s.lastIndexOf(t));	
		System.out.println("trim :"+s.trim());
		System.out.println("LastIndex of :"+s.lastIndexOf(s, 4));
		System.out.println("Replace :"+s.replace("a", "y"));
		}
}
