package MethodsPractice;


class Calculator{
	int  add(int n1,int n2) {
		int r= n1+n2;
		return r;
	}
	
	int multiplication(int num1,int num2) {
		int op=num1*num2;
		return op;
	}
}

public class Demo {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Calculator calc = new Calculator();
		int result=calc.add(10,2 );
		System.out.println("The Addition of the two Numbers You Entered:"+result);
		int result1=calc.multiplication(22,24 );
		System.out.println("The Multipication of the two Numbers You Entered:"+result1);

	}

}
