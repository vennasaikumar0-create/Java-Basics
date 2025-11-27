package com.www.oops;
 
public class Animal_Park {
	public static void main (String[] args){
		Animal a;
		a=new Dog();
		a.sound();
		a=new Cow();
		a.sound();
		a=new Cat();
		a.sound();
	}
}