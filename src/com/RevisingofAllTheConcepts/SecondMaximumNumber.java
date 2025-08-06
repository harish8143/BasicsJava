package com.RevisingofAllTheConcepts;

public class SecondMaximumNumber {
	public static void main (String[]args) {
		int a=0;
		int b=1;
		int range=10;
		
		int maximum=0,maximum2=0;
		for (int i=2;i<=range;i++) {
			int result=a+b;
			System.out.println(" "+result);
			a=b;
			b=result;
			
			if(result > maximum) {
				maximum2=maximum;
				maximum=result;
			}
			System.out.println("maximum is"+" "+maximum+" "+"Maximum2 is"+maximum2);	
		}
		
		
	}

}
