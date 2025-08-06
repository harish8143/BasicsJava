package com.telusko;

import java.util.Scanner;

public class LogicalOps {
	public static void main (String []args) {
		int a=3;
		int b=7;
		System.out.println((a>b)&&(a<b));
		System.out.println((a>b)||(a<b));
		System.out.println(!((a>b)||(a<b)==(a==b)));
		
		Scanner scan=new Scanner(System.in);
		double c,d;
		System.out.println("Please Enter the value:");
		c=scan.nextDouble();
		d=scan.nextDouble();
		System.out.println((a>b)&&(a<b));
		System.out.println((a>b)||(a<b));
		System.out.println(!((a>b)||(a<b)==(a==b)));
			
		
	}

}