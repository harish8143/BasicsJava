package com.RevisingofAllTheConcepts;

public class MaximumNumber {
	public static void main (String[]args) {
		int a=0;
		int b=1;
		int maximum=0;
		int result=0;
		int range=10;
		for (int i=2;i<=range;i++) {
			result=a+b;
			a=b;
			b=result;
			System.out.println(" "+result);
		}
		if(result > maximum) {
			maximum=result;
			System.out.println(maximum+" This is maximum Number");
		}
	}

}
