package com.RevisingofAllTheConcepts;

class Loading{
	public int addition(int a, int b) {
		return a+b;
	}
	 
	public String concatination(String a,String b) {
		return a+b;
	    	
	    }
	
	public int subtrcation(int a , int b,int c) {
		return b-a-c;
		
	}
}
public class PracticingMethodOverloading {
	public static void main (String[]args) {
		Loading l=new Loading();
		System.out.println(l.concatination("Hello", "Asshu"));
		System.out.println(l.addition(8, 50));
		System.out.println(l.subtrcation(6453223, 45650, 432340));
	}

}
