package Lists;

import java.util.ArrayList;

public class ArrayListPractice2 {
	public static void main (String[]args) {
		ArrayList a = new ArrayList();
		
		a.add(2);
		a.add(3);
		a.add(4);
		a.add("Hello");
		a.add(6);
		a.add(9);
		System.out.println(a);
		System.out.println(a.contains(4));
		System.out.println(a.equals(a));
		System.out.println(a.get(3));
		System.out.println(a.isEmpty());
		System.out.println(a.remove(2));
		System.out.println(a.size());
		System.out.println(a);
	}

}
