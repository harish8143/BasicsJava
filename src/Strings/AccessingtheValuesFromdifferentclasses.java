package Strings;

import java.util.Scanner;

public class AccessingtheValuesFromdifferentclasses {
	public static void main (String[]args) {
		Scanner scan = new Scanner (System.in);
		Toy Teddy =new Toy();
		Teddy.name=scan.nextLine();
		Teddy.price=scan.nextInt();
		System.out.println(Teddy.name);
		System.out.println(Teddy.price);
	
		
		
	}

}
