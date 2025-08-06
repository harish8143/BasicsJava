package com.practice;

import java.util.Scanner;

public class PrimeNo1UsingFOr {
	public static void main(String[]args) {
		int n=13;
		int result = 0;
		for (int i=1;i<=n;i++) {
			if(n%i==0) {
				result++;
			}
		}
		if(result==2) {
			System.out.println("Given Number "+n+"is a Prime Number");
		}
		else {
			System.out.println(n+ ""+"It is not a prime number");
		}
		int num;
		Scanner scan =new Scanner (System.in);
		num =scan.nextInt();
		int res=0;
		for (int i=1;i<=num;i++) {
			if(num%i==0) {
				res++;
			}
		}
		if(res==2) {
			System.out.println("Given Number "+num+"is a Prime Number");
		}
		else {
			System.out.println("Given Number "+num+"is not a Prime Number");
		}
	}

}
