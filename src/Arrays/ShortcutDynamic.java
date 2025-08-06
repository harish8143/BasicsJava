package Arrays;

import java.util.Scanner;

public class ShortcutDynamic {
	public static void main (String[]args) {
		int array[];
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the size of an Array :");
		array=new int[scan.nextInt()];
		for (int i=0;i<array.length;i++) {
			array[i]=i+1;
		}
		for (int i=0;i<array.length;i++) {
			System.out.println(array[i]);
		}
	}

}
