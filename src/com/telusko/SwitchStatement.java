package com.telusko;

import java.util.Scanner;

public class SwitchStatement {
	public static void main (String []args) {
		int mobile;
		mobile = 8;
		switch(mobile) {
		case 1:
			System.out.println("Fan is running");
			break;
		case 2 :
			System.out.println("Light is turned ON");
			break;
		case 3 :
			System.out.println("AC is activated");
			break;
		default :
			System.out.println("Please select the Correct key");
		}
		
//		Making Dynamic
		
		int HR ;
		Scanner scan = new Scanner (System.in);
		System.out.println("plaese Enter the Value :");
		HR=scan.nextInt();
		switch(HR) {
		case 1:
			System.out.println("You are Selected as Intern");
			break;
		case 2:
			System.out.println("You are Selected as FrontEnd Dev");
			break;
		case 3 :
			System.out.println("You are Selected as BackEnd Dev");
			break;
			default :
				System.out.println("You are Rejected");
				break;
		}
		
	}

}
