package Arrays;

import java.util.Scanner;

public class BubbleSorting {
	public static void main (String[]args) {
		int array[];
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the Range");
		array=new int[scan.nextInt()];
		for(int i=0;i<array.length;i++) {
			array[i]=scan.nextInt();
		}
		for (int i=0;i<array.length;i++) {
			for (int j=0;j<array.length-1;j++) {
				if(array[j]>array[j+1]) {
					int temp=array[j];
					array[j]=array[j+1];
					array[j+1]=temp;
				}
			}
		}
		for (int i=0;i<array.length;i++) {
			System.out.println(array[i]);
		}
		
	}

}
