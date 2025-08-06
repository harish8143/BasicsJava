package com.practice;

import java.util.Scanner;

public class PrimeNumberInArray {
	public static void main (String[]args) {
		
		int result=0;
		int range;
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter the Range of an Array :");
		range=scan.nextInt();
		
		int a[]=new int[range];
		System.out.println("Enter the Elements inside the Array :");
		for (int i=0;i<range;i++) {
			a[i]=scan.nextInt();
		

		for (int j=0;j<a[i];j++) {
			if(a[i]%j==0) {
				result++;
			}
			if(result==2) {
				System.out.println("Prime Number");
			}
			else {
				System.out.println("Not Prime");
			}
		}
		}

		
		
	}

}
