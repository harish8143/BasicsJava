package Assignments;

interface Inter{
	
	void method();
	
}

public class Lamda {
	public static void main (String[]args) {
		Inter i =()->{
			System.out.println("This is the Lamda");
		};
		i.method();
		
	}

}
