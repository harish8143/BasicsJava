package com.practice;

import java.util.Scanner;

public class MultiDimensionalArray {
	public static void main (String[]args) {
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter the Number");
		int a[][]=new int [scan.nextInt()][scan.nextInt()];
		for (int i=0;i<a.length;i++) {
			for (int j=0;j<a[i].length;j++) {
				a[i][j]=scan.nextInt();
			}
		}
		for (int i=0;i<a.length;i++) {
			for (int j=0;j<a[i].length;j++) {
				System.out.println(a[i][j]+ " ");
			}
		}
		System.out.println("");
		
	}

}
