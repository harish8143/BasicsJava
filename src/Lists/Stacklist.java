package Lists;

import java.util.Stack;

public class Stacklist {
	public static void main (String[]args) {
		Stack s=new Stack();
		s.push(2);
		s.push(3);
		s.push("HEllo");
		s.push(9);
		s.push(6);
		System.out.println(s);
		System.out.println(s.peek());
		System.out.println(s.pop());	
		s.pop();
		s.pop();
		System.out.println(s.contains(3));
		
		System.out.println(s.equals(s));
//		System.out.println(s.isEmpty());
//		System.out.println(s.reversed());
		System.out.println(s.search(3));
	}

}
