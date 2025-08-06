package com.practice;

import java.util.Scanner;

public class ArraysShortcut {
	public static void main (String[]args) {
		
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter a Number");
		 int array[]=new int[scan.nextInt()];
		 for (int i=0;i<array.length;i++) {
			 array[i]=i+1;
		 }
		 for(int i=0;i<array.length;i++) {
			 System.out.println(array[i]+" ");
		 }
		 System.out.println();
	}

}
