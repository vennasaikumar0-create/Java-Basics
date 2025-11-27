package com.www.nt;

public class String_s {
	public static void main(String[] args) {
		String s= "Common String Methods";
		String str="Methods";
		System.out.println(s.substring(0));
		System.out.println(s.substring(1));
		System.out.println(s.substring(2));
		System.out.  println(s.substring(3));
		System.out.println(s.substring(4,14));
		System.out.println(s.substring(6,13));
		System.out.println(s.replace('m','a'));
		System.out.println(s.contains("s"));
		System.out.println(s.startsWith("Common"));
		System.out.println(s.endsWith(str));
		System.out.println(s.indexOf("o"));
		System.out.println(str.lastIndexOf("s"));
		System.out.println(str.split(s));
	
		meth();
		 meth2();
		  meth3();
		   method4();
		}
		
	
	public static void meth() {
		String str="Saikumar";//==compares the addresses in strings
		String s="Saikumar";//equals method compares content in strings
		String st="abcdef";
		String sa="Nexnora";
		String sai=new String("Nexnora");
		String sat=new String("Nexnora");
		sai="fghjkl";
		System.out.println("fghj"+sai);
		boolean bools=(sai==sat);
		boolean bo=sai.equals(sat);
		System.out.println(bools);
		System.out.println(bo);
		System.out.println(str.intern()); 
		  System.out.println(st);
		  System.out.println("str==s =:"+(s==str));
		  System.out.println("s.equals(str =:)"+s.equals(str));
		  System.out.println("str.equals(str :)"+str.equals(str));
		  System.out.print("s.equals(s)==str.equals(str) =:");
		  System.out.println(s.equals(s)==str.equals(str));
		  System.out.println(sai.equals(sa)); System.out.println(sai==sa); 
		
	}
	public static void meth2() {
	String s="nexnora";
	String str="nEXnora";
	String t=new String("HJkjn ");
	boolean bool=(s==str);
	boolean boo=s.equals(str);
	boolean b=s.equalsIgnoreCase(str);
	System.out.println(bool);
	System.out.println(boo);
	System.out.println("s.intern() =:"+s.intern());
	System.out.println("asdfgh".intern());
	System.out.println(s.equalsIgnoreCase(str)==!(s==str));	
	System.out.println("asdf"+"nexnora");
	System.out.println("asdf"+s);
	System.out.println("asdf"+"nexnora"==("asdf"+s));
	System.out.println("asdf"+"nexnora".equals(("asdf"+s)));

}
	public static void meth3() {
		String s="Nexnora";
		s=s.toLowerCase();
		char ch='a';
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
			System.out.println(ch+" : is Vowel");	
			}
		else
			System.out.println(ch+" is consonant");
		}
	
	public static void method4() {
		String s="NexnoRA";
		s=s.toLowerCase();
		for(int i=1;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				System.out.println(ch+" : is Vowel");	
				}
			else
				System.out.println(ch+" : is Consonant");					
			}
		System.out.println(s.charAt(5));
		}
	
}
	
