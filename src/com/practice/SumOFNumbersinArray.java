package com.practice;

import java.util.Scanner;

public class SumOFNumbersinArray {
	public static void main  (String[]args) {
		int range;
		int result=0;
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the Range of an Array :");
		range=scan.nextInt();
		int a[]=new int[range];
		System.out.println("Enter the Elements inside the Array :");
		for (int i=0;i<range;i++) {
			a[i]=scan.nextInt();
		}
		System.out.println("The Sum of The Elements inside the Array is:");
		for (int i=0;i<range;i++) {
			result=result+a[i];
		}
		System.out.println(" "+result);
		
	}

}
