package StringMethods;

public class IndexOf {
	public static void main (String[]args) {
		String name1 = new String(" Thanks Hello forh Coming");
		String name2 = new String("Hello");
		System.out.println(name1);
		System.out.println(name2);
		System.out.println(name1.indexOf(name2));
		System.out.println(name1.indexOf('H'));
		System.out.println(name1.indexOf('h'));
		System.out.println(name1.lastIndexOf('h'));
		System.out.println(name1.indexOf('z'));
		System.out.println(name1.lastIndexOf('x'));
		System.out.println(name1.charAt(9));
	}

}
