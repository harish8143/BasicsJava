package StringMethods;

public class StringMethodEquals {
	public static void main (String[]args) {
		String a="Bob";
		String b="bob";
//It will Check the address of the  Location string a="Bob" And It Belongs To Class
		String name1=new String("Hello");
		String name2=new String("Hello");
//		It is Belongs to Memory Location
		System.out.println(name1);
		System.out.println(name2);
		System.out.println(name1 == name2);
		System.out.println(name1.equals(name2));
		System.out.println(a==b);
	}

}
