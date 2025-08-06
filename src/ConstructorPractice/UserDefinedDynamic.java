package ConstructorPractice;

import java.util.Scanner;

class information{
	int age;
	String name;
	public information(int a,String b) {
//		System.out.println(name+" " +"He is my student"+"And he's age is"+" "+age);
		System.out.println("memory allocated sucessfully");
		age=a;
		name=b;
		
	}
}

public class UserDefinedDynamic {
	public static void main (String[]args) {
		Scanner scan = new Scanner (System.in);
		information info = new information(scan.nextInt(),scan.next());
		System.out.println(info.name);
		System.out.println(info.age);
	}

}
