package com.RevisingofAllTheConcepts;

public class FibbonacciSeries {
	public static void main (String[]args) {
		int a=0;
		int b=1;
		int result=0;
		for(int i=2;i<=10;i++) {
			result=a+b;
			a=b;
			b=result;
			System.out.println("  "+result);
		}
	}

}
