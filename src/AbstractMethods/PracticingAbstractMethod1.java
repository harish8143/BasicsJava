package AbstractMethods;

abstract class Abs{
	public abstract void generate();
	String name;
	int age;
	public void method1() {
		System.out.println("This is method Creation in Abstract class");
	}
}

class multi extends Abs{

	
	public void generate() {
		// TODO Auto-generated method stub
		System.out.println("This is the Data Has been Stored In a Security Valt");
	}
	
}

public class PracticingAbstractMethod1 {
	public static void main (String[]args) {
		multi m= new multi();
		m.method1();
		m.generate();
	}

}
