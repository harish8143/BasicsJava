package com.practice;

import java.util.Scanner;

public class PracticingExercies {
	public static void main (String[]args) {
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter Your Name :");
		String Name =scan.next();
		System.out.println("Enter Your Age :");
		int Age=scan.nextInt();
		System.out.println("This is the Name"+Name+"You have Entered"+"And This is the Age "+Age);
	}

}
