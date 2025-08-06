package com.RevisingofAllTheConcepts;

abstract class Abs{
	public abstract void prints();
	public void display() {
		System.out.println("This is the method is displaying in the abstartct class");
	}
}

class abc extends Abs{

	@Override
	public void prints() {
		// TODO Auto-generated method stub
		System.out.println("This is the method which are implemented using abstract");
	}
	
}

public class PracticingAbstractMethods {
	public static void main (String[]args) {
		abc a=new abc();
		a.display();
		a.prints();
	}

}
