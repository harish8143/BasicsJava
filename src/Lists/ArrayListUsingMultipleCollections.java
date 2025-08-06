package Lists;

import java.util.ArrayList;

public class ArrayListUsingMultipleCollections {
	public static void main (String[]args) {
		ArrayList list=new ArrayList();
		ArrayList dummy =new ArrayList();
		dummy.add(2);
		dummy.add(3);
		dummy.add(4);
		dummy.add(6);
		dummy.add("Hello");
		dummy.add(8);
		dummy.add(9);
		dummy.add(1);
		
		list.add("Adding another Collection in ArrayList");
		list.add(dummy);
		System.out.println(list);
	}

}
