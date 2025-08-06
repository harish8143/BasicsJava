package com.practice;

import java.util.Scanner;

public class CheckingTemperature {
public static void main(String[]args) {
	int a;
	Scanner scan =new Scanner (System.in);
	System.out.println("Enter Your Temperature");
	a=scan.nextInt();
	
	if((a>=0)&& (a<=20)) {
		System.out.println("You are in 'Normal Temperature'");
	}
	if((a>=21)&&(a<=40)) {
		System.out.println("You are in 'Heat Temperature'");
	}
	if((a>=41)&&(a<=80)) {
		System.out.println("You are 'Hight Temperature'");
	}
	if((a<=-1)&&(a>=-15)) {
		System.out.println("You are 'Cold Temperature'");
	}
	if((a>=-16)&&(a<=-40)) {
		System.out.println("You are at 'Very High Temperature'");
	}
	
}
}
