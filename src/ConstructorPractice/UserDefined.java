package ConstructorPractice;

class Constructor{
	int A;
	int B;
	public Constructor(int a,int b) {
		System.out.println("Memory Allocated sucessfully");
		 A=a;
		 B=b;
	}
}

public class UserDefined {
	public static void main (String[]args) {
		Constructor c= new Constructor(6,7);
		System.out.println(c.A+" "+c.B);
	}

}
