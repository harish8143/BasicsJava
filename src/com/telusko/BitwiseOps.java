package com.telusko;

import java.util.Scanner;

public class BitwiseOps {
	public static void main(String[]args) {
		System.out.println((3&5));
		System.out.println(4|9);
		System.out.println(((3&3) | 5)==(4&5));
		System.out.println(~4);
		System.out.println(4^2);
		System.out.println(9<<2);
		System.out.println(9>>2);
		
		Scanner scan = new Scanner (System.in);
		int a,b;
		System.out.println("Enter the value:");
		a=scan.nextInt();
		b=scan.nextInt();
		System.out.println((a&b));
		System.out.println(a|b);
		System.out.println(((a&b) | b)==(a&b));
		System.out.println(~a);
		System.out.println(a^b);
		System.out.println(a<<b);
		System.out.println(a>>b);
		
		
	}

}
