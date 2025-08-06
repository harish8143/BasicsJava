package Recalling;

import java.util.Scanner;

public class Input {
	public static void main (String[]args) {
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter the Number :");
		int a=scan.nextInt();
		if(a>=1) {
			System.out.println("this is an Positive Number");
		}
		else if(a<=-1) {
			System.out.println("This is an Negative Number");
		}
		else {
			System.out.println("Give me the Correct Number");
		}
	}

}
