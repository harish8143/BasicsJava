package com.RevisingofAllTheConcepts;

public class primeNumber {
	public static void main (String[]args) {
		int number=5;
		int count=0;
		for (int i=1;i<=5;i++) {
			if(number%i==0) {
				count++;
			}
		}
		if(count ==2) {
			System.out.println(number+" "+"This is a Prime Number");
		}
		else {
			System.out.println(number+" "+"This is not a prime Number");
		}
	}

}
