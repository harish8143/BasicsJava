package Arrays;

import java.util.Scanner;

public class DynamicArray {
	public static void main (String[]args) {
		int size;
		Scanner scan =new Scanner (System.in);
		System.out.println("Enter sie of an Array :");
		size=scan.nextInt();
		int a[]=new int[size];
		System.out.println(a.length);
	}

}
