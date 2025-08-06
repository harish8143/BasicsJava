package com.practice;

class Calculator{
	public int add(int a,int b) {
		return a+b;
	}
	public int add(int a, int b, int c) {
		return a+b+c;
	}
	public double add(double a ,double b) {
		return a+b;
	}
}

public class MethopodOverloading {
	public static void main (String[]args) {
		Calculator c=new Calculator();
		System.out.println(c.add(33.4, 555.9));
		System.out.println(c.add(3, 6));
		System.out.println(c.add(3,4 ,6));
		String originalStr = "Hello";
		String reversedStr = "";

		for (int i = 0; i < originalStr.length(); i++) {
		  reversedStr = originalStr.charAt(i) + reversedStr;
		}

		System.out.println("Reversed string: "+ reversedStr);
	}

}
