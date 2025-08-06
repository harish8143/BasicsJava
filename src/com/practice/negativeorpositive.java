package com.practice;

import java.util.Scanner;

public class negativeorpositive {
	public static void  main (String[]args) {
		int a;
		Scanner scan=new Scanner(System.in);
		a=scan.nextInt();
		if(a>=1) {
			System.out.println("This is positive Number");
		}
		if(a<=-1){
			System.out.println("This is Negative Number");
		}
		else{
			System.out.println("Invalid Input");	
		}
	}

}
