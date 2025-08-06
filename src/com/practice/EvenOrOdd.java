package com.practice;

import java.util.Scanner;

public class EvenOrOdd {
	public static void main (String[]args) {
		int a;
		Scanner scan=new Scanner (System.in);
		a=scan.nextInt();
		if(a%2==0) {
			System.out.println("This is even Number");
		}
		else {
			System.out.println("This is Odd Number");
		}
		
	}

}
