package com.www.nt;

public class Small {
	public static void main(String[] args) {
	System.out.println("printing small alphabets :");
	
	for(int num=97;num<123;num++) {
		char alpha=(char) num;
		System.out.print(alpha+" ");			
	}
	System.out.println();
	System.out.println("Printing reverse order of small alphabet letters");
	System.out.println();
	for(int nm=122;nm>96;nm--) {
		char rev_alpha=(char) nm;
		System.out.print(rev_alpha+" ");
	}
  }
}
