package com.practice;

interface TV{
	void controll();
	 static void getremote() {
		System.out.println("we can controll th TV using the Remote");
	}
}

class power implements TV{

	@Override
	public void controll() {
		// TODO Auto-generated method stub
		System.out.println("We can Handle the TV and Channels using Remoite Functionality");
	}	
}
public interface Interfaces {
	public static void main (String[]args) {
		TV t=new power();
		t.controll();
		TV.getremote();
		
	}
	

}
