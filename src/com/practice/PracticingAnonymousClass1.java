package com.practice;

interface Room{
	public void rent();
}

public class PracticingAnonymousClass1 {
	public static void main (String[]args) {
		Room r= new Room() {
			public void rent() {
				System.out.println("This is Running in Anonymous Class");
			}
		};
		r.rent();
	}

}
