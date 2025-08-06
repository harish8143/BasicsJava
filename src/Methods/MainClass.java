package Methods;

import java.util.Scanner;

public class MainClass {
	public static void main(String[]args) {
		Scanner scan = new Scanner (System.in);
		Arguments ag = new Arguments();
		String Teddy="Luffy";
		String name=ag.greeting("Dolly");
		
		System.out.println(name);
	}

}
