package com.practice;

public class FibboniccaSeriesPrimeNumber {
	public static void main (String[]args) {
		int range=10;
		int a=0;
		int b=1;
		int c;
		int res=0;
		for (int i=2;i<=range;i++) {
			c=a+b;
			a=b;
			b=c;
		for(int j=2;j<=c;j++) {
			if(c%2==0) {
				res++;
				break;
			}
		}
		if(res!=2) {
			System.out.println(c+"is a Prime Number");
		}
		else {
			System.out.println(c+"is not a Prime Number");
		}
		}
		
	}

}
