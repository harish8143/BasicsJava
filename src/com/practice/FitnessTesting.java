package com.practice;

import java.util.Scanner;

public class FitnessTesting {
public static void main (String[]args) {
	int weight,height;
	Scanner scan=new Scanner (System.in);
	System.out.println("weight :");
	System.out.println("Height :");
	weight=scan.nextInt();
	height=scan.nextInt();
	if(((weight>=100)&&(weight<=150))&&((height>=7.5)&&(height<=9-0))) {
		if(height>=6.5) {
			System.out.println("Controll Your HEight");
		}
		System.out.println("My Adivce is...Please Controll Your Weight,do some Exercise");
	}
	if(((weight>=50)&&(weight<=99))&&((height>=5.0)&&(height<=7.4))) {
		System.out.println("You are maintaining Good deit..Continue");
	}
	
}
}
