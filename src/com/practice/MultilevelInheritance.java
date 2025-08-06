package com.practice;

	class Student{
		String collegeName="CMR College of Engineering and Technology";
		String Room="A section";
		public void Section() {
			System.out.println("This is the Name of the college "+collegeName+"and Students Section");
		}
	}
	
	class Teacher extends Student{
		String teacherName="Ravi";
		public void Staff() {
			System.out.println("This is the Name of the Lecturer"+teacherName+"and he is teaching in the colege of "+collegeName);
		}
	}
	
	class college extends Teacher{
		int Revenue=10000;
		public void Runs() {
			System.out.println("The College Revenue is"+Revenue+"and "
			+ "the main Proffesor the college is"+teacherName+"and he will teach the Class of "+Room);
		}
	}
	public class MultilevelInheritance {
	public static void main (String[]args) {
		college c=new college();
		c.Runs();
		c.Staff();
		c.Section();
	}

}
