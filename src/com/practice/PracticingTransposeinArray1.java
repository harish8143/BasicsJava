package com.practice;

public class PracticingTransposeinArray1 {
	public static void main (String[]args) {
		int a[][]= {{1,2,3},{4,5,6}};
		int b[][]=new int[a[0].length][a.length];
		for (int row=0;row<a.length;row++) {
			for (int col=0;col<a.length;col++) {
				b[row][col]=a[col][row];
			}
		}
		for (int array[]:b) {
			for (int i:array)
			System.out.println(i+" ");
		}
		System.out.println(" ");
	}

}
