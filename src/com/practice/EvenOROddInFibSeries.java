package com.practice;

public class EvenOROddInFibSeries {
	public static void main (String[]args) {
		int range=10;
		int a=0;
		int b=1;
		for(int i=1;i<=range;i++) {
			int c=a+b;
			a=b;
			b=c;
			if(c%2==1) {
				System.out.println(c);
			}
			
		}
	}

}
