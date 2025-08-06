package com.RevisingofAllTheConcepts;


class SportsBike{
	String name="Bike";
	int topSpeed=0;
	public void run() {
		System.out.println(name+" "+"Is Running at speed of "+topSpeed+"Kmph");
	}
}
class Hayabusa extends SportsBike{
	Hayabusa(){
		 name="Hayabusa";
		 topSpeed=500;
	}
}
class HayabusaJr extends Hayabusa{
	HayabusaJr(){
		 name="HayabusaJr";
		 topSpeed=1000;		
	}

}

public class MultiLevelInheritance2 {
	public static void main (String[]args) {
		Hayabusa s1=new Hayabusa();
		HayabusaJr s2=new HayabusaJr();
		s1.run();
		s2.run();
	}

}
