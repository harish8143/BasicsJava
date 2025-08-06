package PracticingFileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class UserEnteringTheData {
	public static void main (String[]args) throws IOException {
		Scanner scan = new Scanner (System.in);
		String path = "C:\\Users\\manju\\OneDrive\\Pictures\\Screenshots\\Documents/Second.txt";
		File file = new File(path);
		try {
			if(!file.exists()) {
				file.createNewFile();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		int age;
		String name;
		System.out.println("Enter Your Name : ");
		name=scan.nextLine();
		System.out.println("Enter Your Age : ");
		age=scan.nextInt();
		System.out.println(name+" "+age);
		
		FileWriter fw = new FileWriter(file,true);
		fw.write("\nName :"+name);
		fw.write("\nAge :"+age);
		fw.close();
		
		
	}

}
