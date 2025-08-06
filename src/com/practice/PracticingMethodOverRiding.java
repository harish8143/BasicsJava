package com.practice;

class showRoom{
	String companyName="Triump";
	int turnOver=10000;
	String location="Hyderabad";
	int est=1990;
	public void check() {
		System.out.println("is a Company established in a year"+est+"And the turnOver is");
	}
	public void getcompanyName() {
		System.out.println(companyName+"This has to be overided");
	}
}

class serviceCenter extends showRoom{
	String companyName="Hayabusa";
	public void getcompanyName() {
		System.out.println(companyName+"This is the overriiding method");
	}
	public void check() {
		System.out.println("This is to be Overriding method from child class");
	}
}

public class PracticingMethodOverRiding {
	public static void main (String[]args) {
		serviceCenter sc=new serviceCenter();
		sc.getcompanyName();
	}

}
