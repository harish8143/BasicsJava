package FinalKeyWordPractice;

class Book{
	final String name="Luffy";
	int price=3000;
	final String AuthorName="me";
	public final void content() {
		System.out.println("There is no Content in this Book");
		System.out.println(name);
		System.out.println(price);
		System.out.println(AuthorName);
	}
}
class publisher extends Book{
	String name="publisher";
	int price=200;
	String AuthorName="You";
	
	
}

public class PracticingFinal {
	public static void main (String[]args) {
		publisher p=new publisher();
		p.content();
	}

}
