package Assignments;

import java.util.Scanner;

public class PrimeNumberLogic {
	public static void main (String[]args) {
		int i,j;
		int result=0;
		Scanner scan =new Scanner (System.in);
		j=scan.nextInt();
		
		for ( i=1;i<=j;i++) {
			if(j%i==0) {
				result++;
			}
		}
		if(result==2) {
			System.out.println("it is prime");
		}
		else {
			System.out.println("it is not");
		}
		
		
	}

}
