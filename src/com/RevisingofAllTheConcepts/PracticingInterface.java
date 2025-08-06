package com.RevisingofAllTheConcepts;

 interface Main {
      public void implement();
      public static void display() {
    	  System.out.println("this is the method in interface class");
      }
}

class example implements Main{

	@Override
	public void implement() {
		// TODO Auto-generated method stub
		System.out.println("This is the method justnow me have implemented");
	}
}
public class PracticingInterface{
	public static void main (String[]args) {
		Main m =new example();
		m.implement();
		Main.display();
	}
}
