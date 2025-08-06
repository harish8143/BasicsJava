package LambdaExpression;

interface college{
	int method(int a, int b);
}

public class PrcaticingLambdaExpression2 {
	public static void main (String[]args) {
		college c=(a,b)->a+b;
				     System.out.println(c.method(4,5));
	}

}
