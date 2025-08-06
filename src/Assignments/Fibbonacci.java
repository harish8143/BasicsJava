package Assignments;

public class Fibbonacci {
	public static void main (String[]args) {
		int a=0;
		int b=1;
		int range=10;
		int empty;
		for (int i=2;i<range;i++) {
			 empty=a+b;
			a=b;
			b=empty;
			System.out.println(empty);
		}
		
	}

}
