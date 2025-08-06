package InterfacesPractice;

interface Luffy{
	String name="Developer";
	
	public void gaming();
	public static void getName() {
		System.out.println("This is Using static method in Interface");
	}
	public  void checking();
	
}

class naruto implements Luffy{

	@Override
	public void gaming() {
		// TODO Auto-generated method stub
		System.out.println("This is Using Abstract Methods");
		
	}
//

	@Override
	public void checking() {
		// TODO Auto-generated method stub
		System.out.println("Hi"+name);
	}
}

public class PracticingInterfaces1 {
	public static void main (String[]args) {
     Luffy l= new naruto();
	   l.gaming();
	   l.checking();
	   
	  
	   
	}

}
