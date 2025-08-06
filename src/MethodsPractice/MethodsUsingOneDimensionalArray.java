package MethodsPractice;

import java.util.Scanner;

public class MethodsUsingOneDimensionalArray {
	Scanner  scan = new Scanner (System.in);
	int []setArray(){
		int a[]=new int[scan.nextInt()] ;
		for (int i=0;i<a.length;i++) {
			a[i]= scan.nextInt();
		}
		
		return a;
	}
	void printArray(int a[]) {
		for (int i:a) {
			System.out.print(i+" ");
		}
	}
	public static void main (String[]args) {
		
		 MethodsUsingOneDimensionalArray md = new  MethodsUsingOneDimensionalArray();
		 int a[]=md.setArray();
		 md.printArray(a);
	}
}


