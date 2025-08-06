package com.practice;

class Book{
	final String name="me";
	int price=1000;
	final String authorName="author";
	public final void content() {
		System.out.println("There is no chance of changing the Content");
		System.out.println(name);
		System.out.println(price);
		System.out.println("Thanks for reading the Book");
	}
}

class publisher extends Book{
	String name="you";
	int price =100;
	String authorName="publisherAuthor";
	
	
}

public class PracticingFinalKeyWord1 {
	public static void main (String[]args) {
		publisher p=new publisher();
		p.content();
	}

}
