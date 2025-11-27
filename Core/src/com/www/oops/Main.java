package com.www.oops;

public  class Main {
	public static void main(String[] args) {
		Car c=new Honda();
		c.stop();
	}
		
}//Abstraction means you don't worry about how it works you only focus on what it does.
abstract class Car{
	public abstract void stop();//abstract methods do not have a body
}
 class Honda extends Car{
	 @Override
	public void stop() {
		 System.out.println("Honda car started");		
	 }
}

  