package InterfacesPractice;

interface TV{
	public void play();
	void method();
	static void method1() {
		System.out.println("This is a static method which is in interface class ");
	}
}

class Laptop implements TV {
	public void play() {
		System.out.println("Laptop is playing");
	}
	
	public void method() {
		System.out.println("Dummy method");
	}
}

public class Interfaces2 {
	public static void main (String[]args)
	{
		TV tv = new Laptop();
		tv.play();
		tv.method();
		TV.method1();
	}

}
