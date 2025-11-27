package com.www.oops;

public class Single_Inheritance {
	
	public static void main(String[] args) {
		new Thar();
		}
}

class Vehicle {
	Vehicle(){
		System.out.println("Vehicle is driving :");
	
	}
}

class Thar extends Vehicle {
	Thar(){
		
		System.out.println("Car is on Accleration");
	}
} 