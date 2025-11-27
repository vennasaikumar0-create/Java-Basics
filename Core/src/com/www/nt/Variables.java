package com.www.nt;

public class Variables {
	
	static int a=890;
	int instance_var=10;
	int c=0;
	public static void main(String[] args) {
		Variables var=new Variables();
		int local_var=80;
		System.out.println("instance variable: "+new Variables().instance_var);
		// instance variables access with the object or class name
		System.out.println(var.c);
		
		System.out.println("Static variable : "+a);
		
		System.out.println("Local Variable :"+local_var);//upto method only
	}

}
