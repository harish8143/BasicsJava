package Static;

class tcs{
	String name;
	int age;
	static String companyName="TCS Ltd";
}

public class StaticVariablesEx2 {
	public static void main (String[]args) {
		tcs t1=new tcs();
		t1.name="Harish";
		t1.age=20;
		t1.companyName="TCS Ltd";
		tcs t2=new tcs();
		t2.name="Asshu";
		t2.age=25;
//		t2.companyName="tcs  limited";
		System.out.println(t1.name);
		System.out.println(t1.age);
		System.out.println(t1.companyName);
		System.out.println(t2.name);
		System.out.println(t2.age);
		System.out.println(t2.companyName);
		
	}

}
