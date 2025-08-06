package com.telusko;

import java.util.Scanner;

public class RelationalOps {

	public static void main(String[] args) {
		int a=10;
		int b=14;
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a==b);
		System.out.println(a>=b);
		System.out.println(a<=b);
		System.out.println(a!=b);
		
		Scanner scan =new Scanner(System.in);
		double c, d ;
		c=scan.nextDouble();
		d=scan.nextDouble();
		System.out.println(c > d);
		System.out.println(c != d);
		
	}

}
