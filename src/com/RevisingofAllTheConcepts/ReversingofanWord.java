package com.RevisingofAllTheConcepts;

public class ReversingofanWord {
	public static void main (String[]args) {
		String original="Hello";
		String array[]=original.split("");
		String rev="";
		for (int i=array.length-1;i>=0;i--) {
			rev +=array[i];
		}
		System.out.println(rev);
		
	}

}
