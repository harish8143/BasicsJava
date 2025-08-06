package com.RevisingofAllTheConcepts;


class Bike {
	String name="Honda";
	public void Running() {
		System.out.println("The Bike"+name+"is Running at speed of 100kmph");
	}
}

class Key extends Bike{
	String name="Honda Shine";
	public void ChangeRun() {
		super.Running();
		System.out.println("The Bike Honda Shine Is running in the Inheritance");
	}
}

public class PracticingInheritance {
	public static void main (String[]args) {
		Key k=new Key();
		k.ChangeRun();
		
		
	}

}
