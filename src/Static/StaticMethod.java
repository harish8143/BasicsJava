package Static;

class acenture{
	String name;
	int age;
	static String companyName="TCS Ltd";
	public static void greet() {
		int age=20;
		System.out.println("Hello");
		System.out.println(age);
	}
}

public class StaticMethod {
	public static void main (String[]args) {
		acenture t= new acenture();
		acenture t2= new acenture();
		t.greet();
	    System.out.println(t.name="Harish");
	    System.out.println(t.companyName="TCS Ltd");
	    System.out.println(t2.companyName);
	
		
		
	}

}
