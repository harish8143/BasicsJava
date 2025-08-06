package com.practice;

import java.util.Scanner;

public class Tables1UsingFor {
	public static void main(String[] args) {
		int n;
		Scanner scan = new Scanner (System.in);
		n=scan.nextInt();
		
		for(int i=1;i<=10;i++) {
			System.out.println(" " + n+ " * " + i+" = "+(n*i));
		}
	}

}
