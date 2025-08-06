package Methods;

public class MethodOverLoading {
	int age;
	String name;
	public void add() {
		System.out.println("Adding method calling with No parameters");
	}
	public void add (int a) {
		System.out.println("Adding method calling with single parameter Integer");
	}
	public void add(String a,int b) {
		System.out.println("Adding method calling with double parameter");
	}
	public static void main (String[]args) {
		MethodOverLoading mol = new MethodOverLoading();
		mol.add("Harish",21);
	}

}
