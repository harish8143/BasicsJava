package com.practice;


class Biryani{
	int money=100;
	
	void spend() {
		System.out.println("This is the "+money+"Spend on Biryanis");
	}
}

class BiryaniBySon extends Biryani{
	void spendB() {
		System.out.println("This is the Money "+money+"which has been send in the Biryani");
	}
}

public class SingleLevelInheritance {
	public static void main (String[]args) {
		BiryaniBySon c=new BiryaniBySon();
		c.spendB();
		c.spend();
		
	}

}
