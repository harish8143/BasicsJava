package Arrays;

import java.util.Scanner;

public class Dynamic1inArray {
	public static void main (String[]args) {
		int size;
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the size of an Array :");
		size=scan.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the Elements in Array :");
		for (int i=0;i<size;i++) {
			a[i]=scan.nextInt();
		}
		System.out.println("These are the Elements inside an Array :");
		for (int i=0;i<size;i++) {
		System.out.println(a[i]);
		}
	}

}
