package com.RevisingofAllTheConcepts;

import java.util.Scanner;

public class OddNumberUpto50 {
	public static void main (String[]args) {
		int n;
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter the Number");
		n=scan.nextInt();
		for(int i=0;i<=n;i++) {
			if(i%2!=0) {
				System.out.println(i);
			}
		}
	}

}
