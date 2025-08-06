package Sets;

import java.util.HashSet;

public class HashSetPractice {
	public static void main (String[]args) {
//		Actually it is not in Sorted  Order it looks like that
		
		HashSet hs=new HashSet();
		hs.add(1);
		hs.add(2);
		hs.add(-1);
		hs.add(7);
		hs.add(9);
		hs.add(0);
		hs.add(5);
		hs.add(8);
		hs.add(6);
		System.out.println(hs);
		System.out.println(hs.contains(0));
		System.out.println(hs.equals(hs));
		System.out.println(hs.hashCode());
		System.out.println(hs.isEmpty());
		System.out.println(hs.remove(7));
		System.out.println(hs.size());
		System.out.println(hs.toArray());
		System.out.println(hs);
		
		
	}

}
