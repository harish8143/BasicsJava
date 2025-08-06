package com.RevisingofAllTheConcepts;

class School{
	String SchoolName="Oxford High School";
	public void NameOfTheSchool() {
		System.out.println(SchoolName+" "+"This is the Best School I will Suggest and I have Studied ");
	}
}

class Teacher extends School{
	String TeacherName="Neeraja";
	public void NameOfTheTeacher() {
		System.out.println(TeacherName+" "+"She is the Best Teacher.And She Will Teach Hindi.");
	}
}

class Students extends Teacher{
	String studentName="Vedansh";
	public void studentInfo() {
		System.out.println("Hi iam"+" "+studentName+" "+"I am srudying in 9th standerd and this the school");
	}
}
public class PracticingMultilevelInheritance {
	public static void main(String[]args) {
		Teacher t=new Teacher();
		t.NameOfTheSchool();
		t.NameOfTheTeacher();
		Students s=new Students();
		s.NameOfTheSchool();
		s.NameOfTheTeacher();
		s.studentInfo();
		
		
	}

}
