package com.RevisingofAllTheConcepts;

import java.util.Scanner;

public class PrimeNumber1 {
	public static void main (String[]args) {
		int i,n;
		
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter the Number");
		n=scan.nextInt();
		int result=0;
		for (i=1;i<=n;i++) {
			if(n%i==0) {
				 result++;
			}
		}
		if(result==2) {
			System.out.println("This is an Prime Number");
		}
		else {
			System.out.println("This is not a Prime Number");
		}
	}

}
