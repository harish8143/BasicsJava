package com.practice;

class Arithematic{
	String name="Harish";
	
	 int add(int a,int b) {
	 int result=a+b;
	  return result;
	}
	void dummy() {
		System.out.println("This is Dummy method OvverRidded");
	}
}

class Adder extends Arithematic{
//	name="Harish";
	void dummy() {
		System.out.println("This is Overding Method");
		int result=super.add(10,13);
		System.out.println(result);
	}
	
}

public class InheritancePrcatice2 {
	public static void main (String[]args) {
		Adder a= new Adder();
		a.dummy();	
	}

}
