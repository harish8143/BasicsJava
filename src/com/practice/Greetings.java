package com.practice;

import java.util.Scanner;

public class Greetings {
	public static void main (String []args) {
		int a;
		Scanner scan=new Scanner (System.in);
		a=scan.nextInt();
		if((a>=5)&&(a<=11)) {
			System.out.println("Hi,Good Morning");
		}
		if((a>=12)&&(a<=17)) {
			System.out.println("Good AfterNoon");
		}
		if((a>=18)&&(a<=20)) {
			System.out.println("HEy,Good Evening");
		}
		if((a>=21)&&(a<=24)){
			System.out.println("Good Night!");
		}
	}

}
