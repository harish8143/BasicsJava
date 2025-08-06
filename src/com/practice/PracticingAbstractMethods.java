package com.practice;

abstract class Institute{
	
	public abstract void getFees();
	public void display() {
		System.out.println("This is the method in Abstract method");
	}
}

class section extends Institute{
	int fee=10000;

	@Override
	public void getFees() {
		// TODO Auto-generated method stub
		System.out.println("This is the fees For the Higher Education"+fee);
	}
	
}

public class PracticingAbstractMethods {
	public static void main (String[]args) {
		section s= new section();
		s.getFees();
		s.display();
	}

}
