package Arrays;

import java.util.Scanner;

public class TwoDimensionalArrayDynamic {
	public static void main (String[]args) {
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the Size of the matrix:");
		int a[][]=new int[scan.nextInt()][scan.nextInt()];
		
		for (int i=0;i<a.length;i++) {
			for (int j=0;j<a[i].length;j++) {
				a[i][j]=scan.nextInt();
			}
		}
		for (int i=0;i<a.length;i++) {
			for (int j=0;j<a[i].length;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println(" ");
		}
		
		
	}

}
