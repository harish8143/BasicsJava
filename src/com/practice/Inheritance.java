package com.practice;

class parent {
	int money =1000;
	void spend() {
		System.out.println(" Spend " + money + " on  biryani ");
	}
}

class child extends parent{
	
}

public class Inheritance {
	public static void main (String[]args) {
		child harish = new child();
		harish.spend();
		
	}

}
