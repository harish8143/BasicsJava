package com.practice;

public class HowManyTimesDRepeats {
	public static void main (String[]args) {
		String msg="Dont Use , and Dont Allow";
		String values[]=msg.split("");
		int count=0;
		for (int i=0;i<values.length;i++) {
			if(values[i].toLowerCase().equals("D")) {
				count++;
			}
		}
		System.out.println(count);
	}

}
