package com.practice;

public class PracticingForLoop {
	public static void main (String[]args) {
		int num = 0;
		int result=0;
		try {
		
		for (int i=0;i<=num;i++) {
			if(num%i==0) {
				result++;
			}
		}
		if(result==2) {
			System.out.println("This is Prime Number");
		}
		else {
			System.out.println("This is Not a Prime Number");
		}
		}
		catch(Exception e) {
			System.out.println("This is Because of Zero");
		}
	}

}
