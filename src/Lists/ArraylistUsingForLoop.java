package Lists;

import java.util.ArrayList;

public class ArraylistUsingForLoop {
	public static void main (String[]args) {
		ArrayList al=new ArrayList();
		al.add(2);
		al.add(3);
		al.add(4);
		al.add(5);
		al.add(7);
		al.add(6);
		al.add("Hello String");
		
		for (int  i=0;i<al.size();i++) {
			System.out.println(al.get(i));
		}
	}

}
