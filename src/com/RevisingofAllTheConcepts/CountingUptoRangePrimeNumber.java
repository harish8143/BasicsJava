package com.RevisingofAllTheConcepts;

public class CountingUptoRangePrimeNumber {
	public static void main (String[]args) {
//		This is the code for getting output upto range 1 is not prime 2 is a prime and sooo on
		int range=5;
		int count=0;
		
		
		for(int number=1;number<=range;number++) {
	     	 count=0;	
			for (int i=1;i<=number;i++) {
				if(number%i==0) {
					count++;
				}
			}
		
		
		if(count==2) {
			System.out.println(number+" "+" is a prime Number");
		}
		else {
			System.out.println(number+" "+"is not a prime Number");
		}
		}
	}
}
