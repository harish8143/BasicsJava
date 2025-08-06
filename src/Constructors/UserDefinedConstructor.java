package Constructors;

class Company{
	public Company(){
		System.out.println("Memory Allocated Sucessfully");
	}
	public void greet() {
		System.out.println("Greetings");
	}
}

public class UserDefinedConstructor {
	public static void main (String[]args) {
		Company c= new Company();
		c.greet();
	}

}
