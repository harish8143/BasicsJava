package com.telusko;

import java.util.Scanner;

public class ConditionalStatement {
	public static void main (String[]args) {
		int age;
		Scanner scan =new Scanner (System.in);
		age = scan.nextInt();
		if (age >=18) {
			System.out.println("You are Eligible to Vote");
		}
		else {
			System.out.println("You are not Eligible");
		}
	}

}
