package Static;

class teks{
	String name;
	int age;
	static String insName="Accenture";
}

public class StaticVariables {
	public static void main (String[]args) {
		teks t1 = new teks();
		teks t2=new teks();
		t1.age=30;
		t1.name="Harish";
		t1.insName="Accenture";
		t2.age=25;
		t2.name="Asshu";
		
		System.out.println(t1.age);
		System.out.println(t1.insName);
		System.out.println(t1.name);
		System.out.println(t2.age);
		System.out.println(t2.insName);
		System.out.println(t2.name);
		
	}

}
