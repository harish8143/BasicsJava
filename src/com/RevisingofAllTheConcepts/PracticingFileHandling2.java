package com.RevisingofAllTheConcepts;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class PracticingFileHandling2 {
	public static void main (String[]args) throws IOException {
		Scanner scan =new Scanner (System.in);
		String path ="E:\\FileHandling/project.txt";
		String name;
		int salary ;
		File file =new File(path);
		if(file.exists()) {
			file.createNewFile();
		}
		System.out.println("Enter your Name :");
		name=scan.next();
		System.out.println("Enter your Salary");
		salary=scan.nextInt();
		FileWriter writer =new FileWriter(file);
		writer.write("Name :"+name);
		writer.write("'Salary :"+salary);
		System.out.println("If you want to save the data");
		System.out.println("press 1 for saving and press 2 for not");
		int save=scan.nextInt();
		if(save ==1) {
			writer.close();
		}
		else if(save ==2) {
			System.out.println("The data you have inserted it is not saved...");
		}
		else {
			System.out.println("Enter correct input...");
		}
		
		FileReader reader =new FileReader(file);
		BufferedReader br =new BufferedReader (reader);
		
		String line=br.readLine();
		System.out.println("To read this input you have inserted ");
		System.out.println("Please enter true or if not enter false");
		boolean read=scan.nextBoolean();
		if(read ==true) {
			while(line !=null) {
				System.out.println(line);
				line =br.readLine();
			}
		}
		else if(read ==false) {
			System.out.println("Thanks the has been stored sucessfull ");
		}
		else {
			System.out.println("Please give a correct input......");
		}
		
	}

}
