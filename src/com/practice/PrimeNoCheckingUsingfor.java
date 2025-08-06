package com.practice;

import java.util.Scanner;

public class PrimeNoCheckingUsingfor {
	public static void main(String[]args) {
		
		int i,n;
		int res=0;
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter a Number");
		n= scan.nextInt();
		for (i=1;i<=n;i++) {
			if(n%i==0) {
				res++;
			}
		}
		if(res==2) {
			System.out.println("Given Number "+n+"is a prime Number");
		}
		else {
			System.out.println("Given Number "+n+"is not a prime number");
		}
	}

}
