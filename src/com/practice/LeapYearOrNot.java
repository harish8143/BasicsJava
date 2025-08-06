package com.practice;

import java.util.Scanner;

public class LeapYearOrNot {
public static void main(String[]args) {
	int a;
	Scanner scan=new Scanner (System.in);
	System.out.println("Enter the Year :");
	a=scan.nextInt();
	if(a%4==0) {
		System.out.println("This is Leap Year");
	}
	else {
		System.out.println("This is not Leap Year");
	}
}
}
