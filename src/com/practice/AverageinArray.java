package com.practice;

import java.util.Scanner;

public class AverageinArray {
	public static void main (String[]args) {
		int average;
		int range;
		int result=0;
		int avg=0;
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the Range of an Arraya :");
		range=scan.nextInt();
		int a[]=new int[range];
		System.out.println("Enter the Elements inside an Array :");
		for (int i=0;i<range;i++) {
			a[i]=scan.nextInt();
		}
		System.out.println("The Average of an Element in an Array:");
		for (int i=0;i<range;i++) {
			result=result+a[i];
			avg=result/a.length;
		}
		System.out.println(" "+avg);
		
		
	}		

}
