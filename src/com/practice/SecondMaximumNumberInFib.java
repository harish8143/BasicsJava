package com.practice;

import java.util.Scanner;

public class SecondMaximumNumberInFib {
	public static void main (String[]args) {
		int a=0;
		int b=1;
		int maximum=0;
		int maximum2=0;
		int range;
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the range:");
		range=scan.nextInt();
		for(int i=3;i<=range;i++) {
			int c=a+b;
			a=b;
			b=c;
			System.out.println(c);
			
			if(c>maximum) {
				maximum2=maximum;
				maximum=c;
				
			}
			
		}
		System.out.println("Second maximum Number is:"+maximum2);
	}

}
