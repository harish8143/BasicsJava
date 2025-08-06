package SuperKeyWord;

class parent{
	String name="Harish";
	int age;
	parent(){
		System.out.println("Memory Created Sucessfully in a parent class");
	}
	public void method(){
		System.out.println("This is the method in a Parent class");
	}
}

class child extends parent{
	child(){
		super();
		System.out.println("Memory Created Sucessfully in child class ");
		
	}
	public void method() {
		System.out.println("This is the method in a child class");
		super.method();
		this.name=super.name;
		System.out.println(name);
	}
}


public class PracticingSuperKEyWord {
	public static void main (String[]args) {
		child c= new child();
		c.method();
	}

}
