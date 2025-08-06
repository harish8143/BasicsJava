package com.RevisingofAllTheConcepts;

import java.util.Scanner;

public class PrimeUsingChat {
	public static void main (String[]args) {
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter the value of N :");
		int N=scan.nextInt();
		System.out.println("This is before configuring the prime");
		for (int i = 2; i <= N; i++) {
		    boolean isPrime = true;
		    for (int j = 2; j <= Math.sqrt(i); j++) {
		        if (i % j == 0) {
		            isPrime = false;
		            break;
		        }
		    }
		    if (isPrime) System.out.println(i);
		}
		System.out.println("This is After configuring the prime");
	}

}
