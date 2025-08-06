package Methods;

import java.util.Scanner;

class Arrays{
	Scanner scan=new Scanner(System.in);
	
	public int []setArray(){
		int array[]=new int[scan.nextInt()];
		for(int i=0;i<array.length;i++) {
			array[i]=scan.nextInt();
		}
	
		return array;
	}
	public void printArray(int array[]) {
		for (int i:array) {
			System.out.println(i+" ");
		}
	}
}

public class MethodsUsingArray {
	public static void main (String[]args) {
		Arrays a=new Arrays();
		int array[]=a.setArray();
		a.printArray(array);
	}

}
