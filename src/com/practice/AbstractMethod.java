package com.practice;


 abstract class display{
	public abstract void prints();
	public void abs() {
		System.out.println("This is the Method in Abstract Class");
	}
}
 
 class abs2 extends display{

	@Override
	public void prints() {
		// TODO Auto-generated method stub
		System.out.println("This is the method where we can implements all Unimplemented methods");
	}
	 
 }

public class AbstractMethod {
	public static void main (String[]args) {
		abs2 a=new abs2();
		a.abs();
		a.prints();
		
	}

}
