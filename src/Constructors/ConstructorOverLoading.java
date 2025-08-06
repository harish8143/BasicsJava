package Constructors;

public class ConstructorOverLoading {
	int age;
	String name;
	public  ConstructorOverLoading() {
		
	}
	public ConstructorOverLoading(int a,String b) {
		age=a;
		name=b;
	}
	public ConstructorOverLoading(String a,int b) {
		name=a;
		age=b;
	}
	public static void main (String[]args) {
		ConstructorOverLoading cov=new ConstructorOverLoading(20,"Frank");
		System.out.println(cov.name);
		System.out.println(cov.age);
	}

}
