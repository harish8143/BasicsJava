package com.RevisingofAllTheConcepts;

class author{
	final String name="Author name";
	final String bookName="Vampire Daires";
	int cost=500;
	public final void print() {
		System.out.println("This is the content");
		System.out.println(name);
		System.out.println(bookName);
		System.out.println(cost);
	}
}
class publisher extends author{
	String name="publisher";
	String bookName="Game of thrones";
	int cost=100;
	public  void pr() {
		System.out.println("This is the content");
		System.out.println(name);
		System.out.println(bookName);
		System.out.println(cost);
	}
}

public class UsingFinalKeyWord {
	public static void main (String[]args) {
		publisher p=new publisher();
		p.print();
	}

}
