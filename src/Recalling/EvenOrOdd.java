package Recalling;

import java.util.Scanner;

public class EvenOrOdd {
	public static void main (String[]args) {
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter the Number :");
		int a=scan.nextInt();
		if(a%2==0) {
			System.out.println("This is an Even Number");
		}
		else {
			System.out.println("This is an Odd Number");
		}
		
	}

}
