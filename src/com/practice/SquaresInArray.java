package com.practice;

import java.util.Scanner;

public class SquaresInArray {
	public static void main (String[]args) {
		int range;
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the Range of an Array :");
		range = scan.nextInt();
		int a[]=new int[range];
		System.out.println("Enter the Elements inside the Array :");
		for (int i=0;i<range;i++) {
			a[i]=scan.nextInt();
		}
	    System.out.println("This is the squareroot of inside the Array :");	
	    for (int i=0;i<range;i++) {
	    	System.out.println(Math.sqrt(a[i])+a[i]);
	    }
  }
	

}
