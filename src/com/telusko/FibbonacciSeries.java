package com.telusko;

public class FibbonacciSeries {
	public static void main(String[]args) {
		int a=0;
		int b=1;
		int result=0;
		int range=9;
		System.out.print(" "+a+" "+b);
		for (int i=3;i<=range;i++) {
			result=a+b;
			a=b;
			b=result;
			System.out.print(" "+result);
		}
	}

}
