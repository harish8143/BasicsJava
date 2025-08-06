package Lists;

import java.util.LinkedList;
import java.util.List;

class students{
	String name;
	int age;
	
	students(String name , int age){
		this.name=name;
		this.age=age;
	}
}

public class StackListSecondWayOfCreating {
	public static void main (String[]args) {
		List <students> l=new LinkedList();
		students s1=new students("Harish", 20);
		students s2=new students("Asshu",10);
		students s3=new students("Rinshu",12);
		l.add(s3);
		l.add(s2);
		l.add(s1);
		for (students s:l) {
			System.out.println(s.name);
			System.out.println(s.age);
		}
		
	}

}
