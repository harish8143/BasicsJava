package com.practice;

import java.util.Scanner;

public class EvenNo1UsingFor {
	public static void main (String[]args) {
		int n;
		Scanner scan =new Scanner (System.in);
		n=scan.nextInt();
		for(int i=0;i<=n;i++) {
			if(i%2==0) {
				System.out.println("It is a even Number ");
			}
//			else {
//				System.out.println("It is not a even number");
//			}
		}
		
	}

}
