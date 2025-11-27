package com.www.nex;
import java.util.Scanner;
public class Reverse {
	public static void main(String[] args) {		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string :");
		String s=sc.nextLine();
		String w="";
		String [] sarr=s.split(" ");	//tihoR htanuruG amrahS
		for(int i=0;i<sarr.length;i++) {
			String str=sarr[i];
		for(int j=str.length()-1;j>=0;j--){
			w=w+str.charAt(j);
		}
		w=w+" ";
		}
		System.out.println(w);
		sc.close();
	}	
	public static void reverse() {
		  
	}
}