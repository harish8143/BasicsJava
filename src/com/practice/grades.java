package com.practice;

import java.util.Scanner;

public class grades {
 public static void main(String[]args) {
	 int a;
	 Scanner scan =new Scanner (System.in);
	 a=scan.nextInt();
	 if(a>=90) {
		 System.out.println("Congratulations you got 'A' grade");
	 }
	 if( (a>=80)&&(a<=89)){
		 System.out.println("You got 'B'  grade");
	 }
	 if((a>=65)&&(a<=79)) {
		 System.out.println("You got 'C' grade");
	 }
	 if((a>=45)&&(a<=64)) {
		 System.out.println("you got 'D' grade");
	 }
	 if((a>=35)&&(a<=44)) {
		 System.out.println("You got 'E' grade");
	 }
	 if(a<=34) {
		 System.out.println("You are failed");
	 }
 }
}
