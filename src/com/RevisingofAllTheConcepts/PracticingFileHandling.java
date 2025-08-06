package com.RevisingofAllTheConcepts;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class PracticingFileHandling {
	public static void main (String[]args) throws IOException {
		Scanner scan =new Scanner (System.in);
		String path ="E:\\FileHandling/practice.txt";
		String name;
		int age;
		String qualification;
		File file =new File(path);
		if(file.exists()) {
			file.createNewFile();
		}
		System.out.println("Enter your Name :");
		name=scan.next();
		System.out.println("Enter yor Age :");
		age=scan.nextInt();
		System.out.println("Enter your quallification :");
		qualification =scan.next();
		
		FileWriter writer =new FileWriter(file);
		writer.write("Name :"+name);
		writer.write("\nAge :"+age);
		writer.write("\nqualification :"+qualification);
		System.out.println("The data you have inserted you want to save");
		System.out.println("For saving the Data enter 1 if not 2");
		int save =scan.nextInt();
		if(save ==1) {
		   writer.close();	
		}
		else if(save ==2) {
			System.out.println("The data has been not saved .....");
		}
		else {
			System.out.println("Please enter correct input");
		}
		
		
		FileReader reader=new FileReader(file);
		BufferedReader br=new BufferedReader(reader);
		String line;
		line=br.readLine();
		System.out.println("The data you have saved you want to seee.....");
		System.out.println("For Seeeing press true   if not   false    ");
		boolean read=scan.nextBoolean();
		if(read == true) {
			while(line !=null) {
				System.out.println(line);
				line=br.readLine();
			}
			br.close();
			
		}
		else {
			System.out.println("Thanks for saving the data......");
		}   

	}

}
