package com.practice;

import java.util.Scanner;

public class PracticingArray4 {
	public static void main (String[]args) {
		Scanner scan =new Scanner (System.in);
		int array[][]=new int [scan.nextInt()][scan.nextInt()];
		for (int i=0;i<array.length;i++) {
			for (int j=0;j<array.length;j++) {
				array[i][j]=scan.nextInt();
			}
		}
		for (int i=0;i<array.length;i++) {
			for (int j=0;j<array.length;j++) {
				System.out.println(array[i][j]);
			}
			System.out.println("    ");
		}
	}

}
