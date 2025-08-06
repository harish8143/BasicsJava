package InterfacesPractice;

interface method{
	String name="Harish";
	String Developer="FullStack Developer";
	public void greet();
	public String wish();
}

class method1 implements method{

	@Override
	public void greet() {
		// TODO Auto-generated method stub
		System.out.println("Hello this is Working!!");
	}
	public String wish() {
		
		System.out.println("Hi"+Developer+" welcome to the Office!");
		
		return Developer; 
	}
	
}

public class Interface1 {
	public static void main (String[]args) {
		method m1=new method1();
		m1.greet();
		m1.wish();
	}

}
