package StringMethods;

public class UpperAndLowerCase {
	public static void main (String[]args) {
		String s="Hello";
		String name=new String("Welcome to teks academy");
		System.out.println(s.toUpperCase());
		System.out.println(name.toUpperCase());
		System.out.println("This is the length of the String:"+" "+s.length());
		System.out.println("This is the length of the String:"+" "+name.length());
		
		String s2="WELCOME";
		String name2=new String("WELCOME TO TEKS ACADEMY");
		System.out.println(s2.toLowerCase());
		System.out.println(name2.toLowerCase());
		System.out.println("This is the length of the String:"+" "+s2.length());
		System.out.println("This is the length of the String:"+" "+name2.length());
	}

}
