package Sets;

import java.util.Scanner;

public class Palindrome{
	public static void main (String []args) {
//		String a="Hello World";
//		String b="WelCome";
//		System.out.println(a.length());
//		System.out.println(b.length());
//		System.out.println(a.length()+b.length());
		  Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        int number = scanner.nextInt();

	        if (isPrime(number)) {
	            System.out.println(number + " is a prime number.");
	        } else {
	            System.out.println(number + " is not a prime number.");
	        }
		
		
		
		
		
	
	}
}