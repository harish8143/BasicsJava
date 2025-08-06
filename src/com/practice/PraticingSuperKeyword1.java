package com.practice;


class method{
	String name="Harish";
	String LName="Stambam";
	public void add() {
		System.out.println("This is the FullName of the Employer :"+"  "+name+LName);
	}
}

class method2 extends method{
	int age=20;
	double d=5444.98;
	method2(){
		System.out.println("Memeory Allocated Sucessfully in child class");
		super.add();
		System.out.println("Sucessfully handled the parent method to child");
	}
	public void del() {
		System.out.println("This is the method in child class");
	}
}
public class PraticingSuperKeyword1 {
	public static void main (String[]args) {
		method2 m2=new method2();
		m2.add();
		m2.del();
	}

}
