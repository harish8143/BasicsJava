package Assignments;

import java.util.Scanner;

public class PrimeLogic {
	public static void main (String[]args) {
		int i,n;
		int result=0;
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter a number :");
		n=scan.nextInt();
		for(i=1;i<=n;i++) {
			if(n%i==0) {
				result++;
			}
		}
		if(result==2) {
			System.out.println("It is Prime");
		}
		else {
			System.out.println("It is Not prime");
		}
	}

}
