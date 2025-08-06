package com.practice;

public class FibbanacciPractice {
	public static void main (String[]args) {
		int a=0;
		int b=1;
		int range=9;
		int result;
		for (int i=3;i<=range;i++) {
			result=a+b;
			a=b;
			b=result;
			System.out.println(result);
		}
	}

}
