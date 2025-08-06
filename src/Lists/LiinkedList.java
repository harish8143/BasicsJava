package Lists;

import java.util.LinkedList;

public class LiinkedList {
	public static void  main(String[]args) {
		LinkedList l=new LinkedList();
		
		l.add(2);
		l.add(3);
		l.add("Hello");
		l.add(5);
		l.add(8);
		l.add(10);
		l.add(1);
		l.add(4);
		System.out.println(l);
		System.out.println(l.contains(5));
		System.out.println(l.element());
		System.out.println(l.equals(l));
		System.out.println(l.get(4));
		System.out.println(l.getFirst());
		System.out.println(l.indexOf(3));
		System.out.println(l.isEmpty());
		System.out.println(l.remove(3));
		System.out.println(l.reversed());
		System.out.println(l.size());
		System.out.println(l);
	}

}
