package com.practice;

import java.util.Scanner;

public class YesORNoInWhileloop {
	public static void main (String[]args) {
		Scanner scan = new Scanner (System.in);
		int input;
		boolean choice=true;
		while(choice) {
			System.out.println("Enter the choice :1-yes/0-No");
			input =scan.nextInt();
			
			if(input==0) {
				choice=false;
				System.out.println("Thanks FOr Running");
			}
			else if(input==1) {
				System.out.println("Thanks For the input Continue");
			}
			else {
				System.out.println("Select Correct Input");
			}
		}
	}

}
