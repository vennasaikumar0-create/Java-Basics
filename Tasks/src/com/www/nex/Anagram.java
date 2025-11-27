package com.www.nex;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
      
    public static boolean is_Anagram(String s, String s1) {
    	//conversion of strings to char array
    	char [] ch=s.toCharArray();
    	char [] ch1=s1.toCharArray();
    	//check for same lengths
    	int n1=s.length();
    	int n2=s1.length();
    	if(n1!=n2) {
    		return false;
    	}
    	//manual sorting for s
    	//Arrays.sort(ch);
    	//Arrays.sort(ch1);
    	
    	for(int i=0;i<n1-1;i++) {
    		for(int j=i+1;j<n1;j++) {
    			if(ch[i]>ch[j]) {
    				char temp=ch[i];
    				ch[i]=ch[j];
    				ch[j]=temp;
    			}
    		}
    	}
    	//manual sorting for n2
    	for(int i=0;i<n2-1;i++) {
    		for(int j=i+1;j<n2;j++) {
    			if(ch1[i]>ch1[j]) {
    				char temp=ch1[i];
    				ch1[i]=ch1[j];
    				ch1[j]=temp;
    			}
    		}
    	}
    	System.out.println("sorted string s :"+Arrays.toString(ch));
    	System.out.println("sorted string s1 :"+Arrays.toString(ch1));
    	//compare characters
    	for(int i=0;i<n1-1;i++) {
    		if(ch[i]!=ch1[i]) {
    			return  false;
    		}
    	}
    	return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two strings:");
        String s = sc.next();
        String s1 = sc.next();

        if (is_Anagram(s, s1)) {
            System.out.println("The two strings are anagram to each other.");
        } else {
            System.out.println("The two strings are not anagram to each other.");
        }

        sc.close();
    }
}
