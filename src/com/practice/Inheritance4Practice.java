package com.practice;

class school{
	String Schoolname;
	String name;
	int id;
	double fee;
	public void section() {
		System.out.println(Schoolname+" "+"This is the best School"+name+" "+"He is the Best Student"+id+" "+"He's id Number is"+" "+fee+"And hes's Fees");
	}
}

class Asection extends school{
	Asection(){
		super.section();
		Schoolname="Oxford High School";
		name="Pranitha";
		id=102;
		fee=456.65;
	
	}
	
}

class Bsection extends Asection{
	Bsection(){
		Schoolname="Chanakya High School";
		name="Harika";
		id=203;
		fee=809.56;
	}
}

public class Inheritance4Practice {
	public static void main (String[]args) {
		Asection a=new Asection();
		Bsection b=new Bsection();
		a.section();
		b.section();
		
	}

}
