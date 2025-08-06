package com.practice;

public class StringMethods {
	public static void main (String[]args) {
		String name=new String("Thanks for coming to the java Class.Hope you had fun");
		String values []=name.split (" ");
		String revStr="";
		for (int i=values.length-1;i>=0;i--) {
			 revStr += values[i]+" ";
		}
		System.out.println(revStr);
		
		
	}

}
