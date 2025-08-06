package com.practice;

import java.util.Scanner;

public class PracticingStdIn {
	public static void main (String[]args) {
		Scanner  scan =new Scanner (System.in);
		int i=scan.nextInt();
		double d=scan.nextDouble();
		System.out.println("Enter Your String :");
		String s= scan.nextLine();
		
		
		
		System.out.println("String :"+ s);
		System.out.println("double :"+d);
		System.out.println("integer :"+i);
	}

}
