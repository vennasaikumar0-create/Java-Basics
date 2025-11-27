package com.www.nt;
public class String_Builder {
	public static void main(String[] args) {
		StringBuilder builder = new StringBuilder("Nexnora");
		System.out.println(builder);
		builder = new StringBuilder("Syneix");
		System.out.println(builder);
		String st = new String("abcde");
		st = new String("wxyz");
		System.out.println(st);
		builder.setCharAt(3, 'g');
		System.out.println(builder);
		builder.append(" Tech");
		System.out.println(builder);
		builder.insert(2, "X");
		System.out.println(builder);
		builder.replace(1, 4, "ZONE");
		System.out.println(builder);
		builder.delete(2, 5);
		System.out.println(builder);
		builder.reverse();
		System.out.println(builder);
		builder.reverse();
		System.out.println(builder);
		System.out.println("Length: " + builder.length());
		System.out.println("Capacity: " + builder.capacity());
		System.out.println("CharAt(2): " + builder.charAt(2));
		builder.deleteCharAt(4);
		System.out.println(builder);
		builder.ensureCapacity(40);
		System.out.println("New Capacity: " + builder.capacity());
	}
}
