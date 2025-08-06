package Methods;

public class Methodcreation {
	public void greeting(String name) {
		System.out.println("Hello"+" "+name+" "+"Hope you had fun");
	}
	public static void main (String[]args) {
	    Methodcreation mc=new Methodcreation ();
	    String name="tony";
	    mc.greeting(name);
		
	}

}
