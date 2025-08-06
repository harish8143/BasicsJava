package DynamicMethodDispatch;

import java.util.Scanner;

public class PrimeNumber {
	public static void main (String[]args) {
		int i , j;

		int result=0; 
		
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter the Number");
		j=scan.nextInt();
		
		for(i=1;i<=j;i++) {
			if(j%i==0) {
				 result++;
			}
		}
		
	
		if(result==2) {
			System.out.println("Given Number"+j +"is a Prime Number");
		}
		else {
			System.out.println("it is not a prime Number");
		}

		
	}

}
