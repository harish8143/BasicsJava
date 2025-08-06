package LambdaExpression;

interface Inter{
	void method();
}

public class PracticingLambda {
	public static void main (String[]args) {
		Inter i=()->{
			System.out.println("This is lambda expression using in main method");
		};
		i.method();
	}
	

}
