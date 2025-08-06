package com.practice;

class A{
	int a=10;
	String s="Welcome";
	public void parent() {
		System.out.println("This is the method which is belongs to Parent class");
	}
}

class B extends A{
	int a;
	
	public void child() {
		
		System.out.println("This is the method belongs to child class"+super.a);	
	}
	public void cc() {
		this.a=super.a;
		super.parent();
	}
}


public class SuperMethods {
	public static void main (String[]args) {
		B b =new B();
		b.child();
		b.cc();
		
	}

}
