package Assignments;

public class Counting1to10primenumbers {
	public static void main (String[]args) {
		  for (int num = 1; num <= 10; num++) {
	            boolean isPrime = true;

	            if (num <= 1) {
	                isPrime = false; // 1 is not a prime number
	            } else {
	                for (int i = 2; i <= num / 2; i++) {
	                    if (num % i == 0) {
	                        isPrime = false;
	                        break;
	                    }
	                }
	            }

	            if (isPrime)
	                System.out.println(num + " is a Prime Number");
	            else
	                System.out.println(num + " is NOT a Prime Number");
	        }
	}

}
