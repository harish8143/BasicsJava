package Sets;

import java.util.TreeSet;

public class practicingTreeSet {
	public static void main (String[]args) {
		TreeSet ts=new TreeSet();
		ts.add(1);
		ts.add(5);
		ts.add(9);
		ts.add(-1);
		ts.add(6);
		ts.add(4);
		ts.add(4);
		ts.add(0);
		ts.add(2);
		System.out.println(ts);
		System.out.println(ts.ceiling(8));
		System.out.println(ts.contains(4));
		System.out.println(ts.first());
		System.out.println(ts.floor(3));
		System.out.println(ts.getFirst());
		System.out.println(ts.getLast());
		System.out.println(ts.hashCode());
		System.out.println(ts.isEmpty());
		System.out.println(ts.last());
		System.out.println(ts.pollFirst());
		System.out.println();
	}

}
