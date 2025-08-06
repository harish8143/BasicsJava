package com.practice;

import java.util.Scanner;

public class MaxNumberinAnArray {
	public static void main (String[]args) {
		int maximum=0;
		int range;
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the Range of an Arraya :");
		range=scan.nextInt();
		int a[]=new int[range];
		System.out.println("Enter the Elements inside an Array :");
		for (int i=0;i<range;i++) {
			a[i]=scan.nextInt();
		}
		System.out.println("The maximum number is :");
		for (int i=0;i<range;i++) {
			if(a[i]>maximum) {
				maximum=a[i];
			}
		}
		System.out.println(" "+maximum);
	}

}
