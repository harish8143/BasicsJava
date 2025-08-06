package Assignments;

public class FibbonacciSeries {
	public static void main (String[]args) {
		int a=0;
		int b=1;
		int res;
		int range=10;
		for (int i=2;i<range;i++) {
			res=a+b;
			a=b;
			b=res;
			System.out.println(res);
		}
	}

}
