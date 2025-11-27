package com.www.oops;
public class Animal{
	void sound() {
		System.out.println("Animals makes sounds :");
	}
}
class Dog extends Animal{
	void sound(){
		System.out.println("Dog is Barking ");
	}
}
class Cow extends Animal{
	void sound(){
		System.out.println("Cow moos ");
	}
}
class Cat extends Animal{
	void sound(){
		System.out.println("Cat is Meow ");
	}
}