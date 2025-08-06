package InterfacesPractice;

interface TV1{
	void play() ;
}
interface TVMech{
	void repair();
	static void method() {
		System.out.println("This is Dummy method in Interface ");
	}
}

class Laptop1 implements TV1,TVMech{
	public void play() {
		System.out.println("Laptop is playing");
	}
	public void repair() {
		System.out.println("Laptop is Repaired");
	}
	
}

public class MultiLevelInheritance {
	public static void main (String[]args) {
		TV1 tv = new Laptop1();
		TVMech tvMech = new Laptop1();
		tv.play();
		tvMech.repair();
		TVMech.method();
	}

}
