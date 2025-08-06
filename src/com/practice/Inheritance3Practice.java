package com.practice;

class Car{
	String companyName="";
	int estYear =0;
	int turnOver=0;
	public void check() {
		System.out.println(companyName+"This is Established Year"+estYear+"And the turnOver is"+turnOver);
	}
	
}

class suzukiHayabusa extends Car{
	suzukiHayabusa(){
		companyName="Hayabusa";
		estYear=1998;
		turnOver=100000;
		
	}
}

public class Inheritance3Practice {
	public static void main (String[]args) {
		suzukiHayabusa s1 = new suzukiHayabusa();   
		s1.check();
	}
	

}
