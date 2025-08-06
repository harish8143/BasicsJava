package Revise;

class College{
	  String Name="Asshu";
	  int Age=10 ;
	  void Section() {
		  System.out.println("The Student Name You have Looking For "+Name + "And "+Age);
	  }
}
class Searching extends College{
	String Name;
	int Age;
	public void Accessing() {
		System.out.println("This is the method for accessing the Parent class"+Name +Age);
	}
}

public class PracticicngInheritanceSingle {
	public static void main  (String[]args)
	{ 
		Searching s=new Searching();
		s.Accessing();
		s.Section();
		
		
	}

}
