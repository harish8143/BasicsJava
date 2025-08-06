package com.practice;

public class PracticingFibSeries1 {
	public static void main (String[]args) {
		int range=15;
		int result;
		int a=0;
		int b=1;
		for (int i=3;i<=range;i++) {
			result=a+b;
			b=a;
			a=result;
			System.out.println(result);
		}
	}

}
