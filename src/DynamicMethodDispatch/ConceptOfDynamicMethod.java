package DynamicMethodDispatch;

class parent{
	public void method() {
		System.out.println("parent Method");
	}
}

class child  extends parent{
	public void method() {
		System.out.println("Child Method");
	}
}

public class ConceptOfDynamicMethod {
	public static void main (String []args) {
		parent p=new child();
		p.method();   
//		->It will call Child Method
		p=new parent();
		p.method();
//		->It will  call Parent method
	}

}
