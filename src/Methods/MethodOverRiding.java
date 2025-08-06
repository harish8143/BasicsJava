package Methods;

class Bike{
	String name;
	int price;
	public void method1() {
		System.out.println("This is a parent method");
	}
}

class Hayabusa extends Bike{
	public void method1() {
		System.out.println("This is a Child Method");
	}
}

public class MethodOverRiding {
	public static void main (String[]args) {
		Hayabusa h= new Hayabusa();
		h.method1();
	}

}
