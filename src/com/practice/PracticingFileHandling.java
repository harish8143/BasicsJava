package com.practice;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class PracticingFileHandling {
	public static void main (String[]args)  {
		Scanner scan = new Scanner (System.in);
		String path="E:\\FileHandling/Third.txt";
		File file =new File(path);
		try {
			file.createNewFile();
			System.out.println("Enter Your Name");
			String Name=scan.nextLine();
			System.out.println("Enter Your Age :");
			int Age=scan.nextInt();
			FileWriter Writer =new FileWriter(file,true);
			Writer.write("\nName :"+Name);
			Writer.write("\nAge :"+Age);
			Writer.write("\nThis is The Data Stored Sucessfully");
			Writer.close();
			
			FileReader fr=new FileReader(file);
			BufferedReader br=new BufferedReader(fr);
			String line;
			line=br.readLine();
			while(line!=null) {
				System.out.println(line);
				line=br.readLine();
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
