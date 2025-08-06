package com.practice;

import java.util.Scanner;

public class PowerofanArray {
	public static void main (String[]args) {
		int range;
		int power;
		double res;
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter the Range of an Array :");
		range=scan.nextInt();
		int a[]=new int[range];
		System.out.println("Enter the Elements Of an Array :");
		for (int i=0;i<range;i++) {
			a[i]=scan.nextInt();
		}
		System.out.println("Enter the Power of an Element");
		power=scan.nextInt();
		System.out.println("The power of an Element of an Array:");
		for (int i=0;i<range;i++) {
			res=Math.pow(a[i], power);	
			System.out.println(" "+res);
		}
	}

}
