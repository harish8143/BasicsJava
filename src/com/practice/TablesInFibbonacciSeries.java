package com.practice;

public class TablesInFibbonacciSeries {
	public static void main (String[]args) {
		int a=0;
		int b=1;
		int range=7;
		int c  ;
		for(int i=3;i<=range;i++) {
			 c=a+b;
			a=b;
			b=c;
			System.out.println(c);
		
			for (int k=1;k<=range;k++) {
			System.out.println(" "+c+" *"+k+" ="+(c*k));
		}
		}
	}

}
