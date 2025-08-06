package com.practice;

class Institute1{
	
	int Fees=30000;
	String s="Oxford";
	public void schoolName() {
		System.out.println("This is the Name of the School"+s+"and The fees we have to pay is "+Fees);
	}
}
class Teacher extends Institute1{
	String t="Neeraja";
	public void schoolName() {
		System.out.println("The Name of the School is "+s+"and the Favorite Teacher is "+t);
	}
}

public class MethodOverriding {
	public static void main (String[]args) {
		Teacher t=new Teacher();
		t.schoolName();
		Institute1 i=new Institute1();
		i.schoolName();
		
		
		
	}

}
