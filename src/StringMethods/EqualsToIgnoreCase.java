package StringMethods;

public class EqualsToIgnoreCase {
	public static void main (String[]args) {
		String s=new String("Bob");
		String s1=new String ("bob");
		System.out.println(s.equalsIgnoreCase(s1));
	}

}
