package Recalling;

import java.util.Scanner;

public class Vowels {
	public static void main (String[]args) {
		String s="Hello World";
		int count =0;
		s=s.toLowerCase();
		for (int i=0;i<=s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				count++;
				System.out.println(ch+"is a vowel");
			}
		}
		System.out.println(count);
		
		
		
	}

}
