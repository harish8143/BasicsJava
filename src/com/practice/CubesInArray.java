package com.practice;

import java.util.Scanner;

public class CubesInArray {
	public static void main (String[]args) {
		int range;
		int result=0;
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the Range of an Array :");
		range = scan.nextInt();
		int a[]=new int[range];
		System.out.println("Enter the Elements in an Array :");
		for (int i=0;i<range;i++) {
			a[i]=scan.nextInt();
		}
		System.out.println("This is the Cube of  inside the Array :");
		for (int i=0;i<range;i++) {
			result=a[i]*a[i]*a[i];
		}
		System.out.println(" "+result);
	}

}
