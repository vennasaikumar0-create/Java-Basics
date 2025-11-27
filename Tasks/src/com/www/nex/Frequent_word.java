package com.www.nex;
import java.util.Scanner;
public class Frequent_word{
    	public static void main(String[] args) {
    		Scanner sc=new Scanner(System.in);
    		System.out.println("Enter the sentence :");
    		String s=sc.nextLine();
    		String word[]=s.split(" ");
    		int n=word.length;
    		int max=0;
    		String most="";
    		for(int i=0;i<n;i++) {
    			int count=0;
    			for(int j=0;j<n;j++) {
    				if(word[i].equals(word[j])) {
    					 count++;
    				}
    			}
    				if(count>max) {
    					max=count;
    					most=word[i];			
    				}			
    		}
    		System.out.println("Most Frequent word:- "+most);
    		sc.close();		
    	}			
}