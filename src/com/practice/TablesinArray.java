package com.practice;

import java.util.Scanner;

public class TablesinArray {
	public static void main (String[]args) {
		int range;
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the Range of an Arraya :");
		range=scan.nextInt();
		int a[]=new int[range];
		System.out.println("Enter the Elements inside an Array :");
		for (int i=0;i<range;i++) {
			a[i]=scan.nextInt();
		
		for (int j=0;j<10;j++) {
			System.out.println(a[i]+"*"+j+"="+(a[i]*j));
		}
		}
	}

}
