package com.practice;

class Bike{
	String bikeName="Hayabusa";
	int price=30000;
	int year=1991;
	String running="500kmph";
	public String runs() {
		System.out.println("Hayabusa is Established in the Year"+year+
				"and the price is "+price+"and it is Running will Running in the Speeed of"+running);
		return bikeName;
	}
}

class updatedBike extends Bike{
	String updatedBike="Hayabusa Jr";
	int price=40000;
	int year=2005;
	String running="600Kmph";
	public void runningUpdate() {
		System.out.println("This is the Updated Bike and the name is"+updatedBike+"and the Past Name is"+bikeName+
				"and it is established in the Year of"+year+"and the Price is "+price);
	}
}

class BikeJR extends Bike{
	String bikeJr="Hayabusa JR JR";
	int year=2015;
	public void Jr() {
		System.out.println("The bike is Established in the Year of "+year+"And the Bike Name is "+bikeJr+
				"and the price is "+price+"and the Running speed is"+running);
	}
}

public class Hirachey {
	public static void main (String[]args) {
		BikeJR b=new BikeJR();
		b.Jr();
	}

}
