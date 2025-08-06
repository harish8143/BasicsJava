package com.RevisingofAllTheConcepts;

import java.util.Scanner;

public class SecondMaximumNo {
	public static void main (String[]args) {
		int a=0;
		int b=1;
		int maximum=0;
		int maximum2=0;
		int n;
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter a Number");
		n=scan.nextInt();
		for (int i=2;i<=n;i++) {
			int c=a+b;
			a=b;
			b=c;
			System.out.println("result"+c);
			if(c>maximum) {
				maximum2=maximum;
				maximum=c;
			}
		}
		System.out.println("2 Maximum number is "+maximum2);
		
	}

}
