package com.practice;

public class Swapping {
	public static void main(String[]args) {
//		Swapping Using Third Variable
		int a=2;
		int b=3;
		int empty;
		System.out.println("Before Swapping a="+a);
		System.out.println("Before Swapping b="+b);
		empty=b;
		b=a;
		a=empty;
		System.out.println("After Swapping a="+a);
		System.out.println("After Swapping b="+b);
		System.out.println(empty);	
		
//		Swapping without Using Third Variable
		int c=4;
		int d=5;
		System.out.println("Before Swapping c="+c);
		System.out.println("Before Swapping d="+d);
		c=c+d;
		d=c-d;
		c=c-d;
		System.out.println("After Swapping c="+c);
		System.out.println("After Swapping d="+d);
		
		
	}

}
