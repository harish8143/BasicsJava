package Arrays;

import java.util.Scanner;

public class TwoDimensionalArrayUsoingMatrixDynamic {
	public static void main (String[]args) {
		Scanner scan = new Scanner (System.in);
		System.out.println("Please Enter the Matrix :");
		int a[][]=new int [scan.nextInt()][scan.nextInt()];
		int b[][]=new int [scan.nextInt()][scan.nextInt()];
		
		if(a.length==b.length && a[0].length==b[0].length) {
		for (int row=0;row<a.length;row++) {
			for (int col=0;col<a[row].length;col++) {
//				(a[row][col])+(b[row][col])=scan.nextInt();
		
			}
		}
		}
		if(a.length==b.length && a[0].length==b[0].length) {
			for (int row=0;row<a.length;row++) {
				for (int col=0;col<a[row].length;col++) {
					System.out.print(a[row][col]+b[row][col]+" ");
				}
				System.out.println(" ");
			}
		}
		else {
			System.out.println("It is unable to perfome the Addition USing Matrix");
		}
	}

}
