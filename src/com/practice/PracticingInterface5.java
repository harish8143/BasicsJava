package com.practice;

interface University{
	int turnOver=199909;
	
	String collegeName="sangai University";
	public void getTurnOver();
	public static void method() {
		System.out.println("This is the Name of the College :"+collegeName);
	}
}

class Branch implements University{
	Branch(){
		
		System.out.println("The memory allocated Sucessfully");
		
	}

	@Override
	public void getTurnOver() {
		// TODO Auto-generated method stub
		
		System.out.println("The TurnOver of the University is :"+turnOver);
	}
	public void getcollegeName() {
		System.out.println("This is the method from Child Class");
	}
}

public class PracticingInterface5 {
	public static void main (String[]args) {
		University b=new Branch();
		b.getTurnOver();
		University.method();
	}

}
