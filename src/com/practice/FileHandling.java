package com.practice;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandling {
	public static void main (String[]args) {
		Scanner scan =new Scanner (System.in);
		
		String path="E:\\FileHandling/Example";
		File file =new File(path);
		try {
			file.createNewFile();
			System.out.println("Enter the Name");
			String Name=scan.nextLine();
			System.out.println("Enter your Age ");
			int Age=scan.nextInt();
			System.out.println("Enter Your Address");
			String Address=scan.nextLine();
			
			FileWriter fw=new FileWriter(path);
			fw.write("Name :"+Name);
			fw.write("Age :"+Age);
			fw.write("Address :"+Address);
			fw.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
