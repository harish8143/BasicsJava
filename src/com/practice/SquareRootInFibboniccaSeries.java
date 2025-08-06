package com.practice;

public class SquareRootInFibboniccaSeries {
	public static void main (String[]args) {
		int range=10;
		int a=0;
		int b=1;
		int c;
		for (int i=1;i<=range;i++) {
			c=a+b;
			a=b;
			b=c;
			System.out.println(Math.sqrt(c)*c);
			
		}
	}

}
