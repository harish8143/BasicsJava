package com.practice;

public class CountingTheSpaces {
	public static void main (String[]args) {
		String s="Hello Thanks for coming to the party. It means a lot ";
		String value[]=s.split("");
		int count =0;
		for (int i=0;i<value.length;i++) {
			if(value[i].equals(" ")) {
				count++;
			}
			System.out.println(count);
		}
		
	}

}
