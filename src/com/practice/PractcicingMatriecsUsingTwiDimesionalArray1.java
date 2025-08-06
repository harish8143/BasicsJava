package com.practice;

public class PractcicingMatriecsUsingTwiDimesionalArray1 {
	public static void main (String[]args) {
		int a[][]= {{1,2,3},{4,5,6}};
		int b[][]= {{7,8,9},{10,11,12}};
		if(a.length==b.length && a[0].length==b[0].length) {
			for (int row=0;row<a.length;row++) {
				for (int col=0;col<b.length;col++) {
					System.out.println(a[row][col]+b[row][col]+"  ");
				}
			}
		}
		else {
			System.out.println("select  a valid input");
		}
	}

}
