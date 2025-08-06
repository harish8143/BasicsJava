package com.practice;

class studentsData{
	public void details(String name,int age) {
		System.out.println(name+"This is the name of the Student"+"And the Age of the student is :"+age);
	}
	public void details(int id,double fee) {
		System.out.println(id+"This is the id of the student"+"And the Student fee is :"+fee);
	}
	public void details(String section) {
		System.out.println("The student who is studying in our School he is at class"+section);
	}
}

public class PrcaticingMethodOverloading1 {
	public static void main (String[]args) {
		studentsData sd=new studentsData();
		sd.details(25,789.89);
	}

}
