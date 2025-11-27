package com.www.nex;
import java.util.Scanner;
public class First_NonRepeated {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string :");
		String s=sc.next();
		sc.close();
		int len=s.length();
		char ch[]=s.toCharArray();
		for(int i=0;i<len-1;i++) {
			int count=0;
			for(int j=0;j<len;j++) {
				if(ch[i]==ch[j]) {
					count++;   
				}}		
			if(count==1) {
			System.out.println(ch[i]);
			break;
			}
		}
	}	
}