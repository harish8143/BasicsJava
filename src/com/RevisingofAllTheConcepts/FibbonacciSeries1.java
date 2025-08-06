package com.RevisingofAllTheConcepts;

public class FibbonacciSeries1 {
	public static void main (String[]args) {
		int a=0;;
		int b=1;
		int range=10;
		for (int i=2;i<=range;i++) {
			int c=a+b;
			a=b;
			b=c;
			System.out.println(c);
		}
	}

}
