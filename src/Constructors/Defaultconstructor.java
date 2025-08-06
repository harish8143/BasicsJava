package Constructors;

class school{
	String teacherName;
	public String schoolName(String teacherName) {
		
		System.out.println(teacherName+" "+"This is the Name of my School Teacher");
		return teacherName;
	}
	
}

public class Defaultconstructor {
	public static void main (String[]args) {
		school s= new school(); 
//		              <- This is the Default Constructor
	     s.schoolName("Neeraja");	                
		                
                     		
	}

}
