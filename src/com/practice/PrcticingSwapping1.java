package com.practice;

public class PrcticingSwapping1 {
	public static void main (String[]args) {
		int a=2;
		int b=3;
		System.out.println("This is Before Sawpping");
		System.out.println("a :"+a+" "+"b :"+b);
		int empty=b;
		b=a;
		a=empty;
		System.out.println("This is After Swapping");
		System.out.println("a :"+a+" "+"b :"+b);
	}

}
