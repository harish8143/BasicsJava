package com.practice;

import java.util.Scanner;

public class EvenOROddInArray {
	public static void main (String[]args) {
		int size;
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the size of an Array :");
		size=scan.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the Elements in an Array :");
		for (int i=0;i<size;i++) {
			
			a[i]=scan.nextInt();
		}
		System.out.println("These are the Elements inside the Array :");
		for (int i=0;i<size;i++) {
			if(i%2==0) {
				System.out.println("The Number"+a[i]+"is Even Number");
			}
			else {
				System.out.println("The Number"+a[i]+"is Odd Number");
			}
			
		}
		
	}

}
