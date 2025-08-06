package com.practice;

import java.util.Scanner;

public class PracticingPrimeNO {
	public static void main (String[]args) {
		int i , n;
		int res;
		
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter a Number");
		n=scan.nextInt();
		int count=0;
		for ( i=1;i<=n;i++) {
			if (n%i==0) {
				count ++;
			}
		}
		if(count ==2) {
			System.out.println("It is a Prime Number");
		}
		else {
			System.out.println("It is not a Prime Number");
		}
	}
}
