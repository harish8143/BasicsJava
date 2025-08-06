package com.RevisingofAllTheConcepts;

class Animal{
	String name="Dog";
	String sound="Barking";
	public void makeSound() {
		System.out.println(name+""+"make sound"+sound);
	}
}
class cat extends Animal{
//	String name="cat";
//	String sound="meow";
	public void makeSound() {
		System.out.println(name+""+"make sound "+sound);
	}
}

public class PracticingMethodOverRiding {
   public static void main (String[]args) {
	   cat c=new cat();
	   c.makeSound();
   }
}
