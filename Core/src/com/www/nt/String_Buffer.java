package com.www.nt;
public class String_Buffer {
	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("Hello World");
		sb.append(" Welcome");
		System.out.println("append :"+sb);//Hello World Welcome
		sb.insert(8, "j");
		System.out.println("insert :"+sb);
		sb.replace(6, 12, " ");
		System.out.println("replace :"+sb);
		sb.delete(6, 12);
		System.out.println("delete :"+sb);
		sb.reverse();
		System.out.println("reverse :"+sb);
		sb.toString();
		System.out.println(sb);
		sb.reverse();
		System.out.println("Reverse :"+sb);
		String s="Welcome to Java";
		System.out.println(s);
	    sb.toString();
	    System.out.println("toString   : " + sb);          
	    sb.reverse();
        System.out.println("Reverse    : " + sb);  	        
        System.out.println("length     : " + sb.length());  
        System.out.println("capacity   : " + sb.capacity());         
        System.out.println("charAt(1)  : " + sb.charAt(1)); 	        
        sb.setCharAt(1, 'a');
        System.out.println("setCharAt  : " + sb);
        sb.ensureCapacity(50);
        System.out.println("After ensureCapacity : " + sb.capacity()); 
        sb.deleteCharAt(4);	        
        System.out.println("deleteCharAt : " + sb);  
	    sb.append(123);
	    System.out.println("append(int) : " + sb);   
	} 
}
