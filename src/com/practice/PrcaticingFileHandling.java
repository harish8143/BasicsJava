package com.practice;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class PrcaticingFileHandling  {
	public static void main (String[]args) throws IOException {
		Scanner scan =new Scanner (System.in);
		String path="E:\\FileHandling/Example2.txt";
		File file =new File(path);
		
		
			
				file.createNewFile();
				System.out.println("Enter Your Name :");
				String Name=scan.nextLine();
				System.out.println("Enter Your Age :");
				int Age=scan.nextInt();
				System.out.println("Enter Your Address :");
				String Address=scan.nextLine();
				
				FileWriter fw=new FileWriter(file);
				fw.write("Name :"+Name);
				fw.write("\nAge :"+Age);
				fw.write("\nAddress :"+Address);
				System.out.println("The Data You have Entered is Saved");
				System.out.println("The Data you want to store give true if not false");
				boolean a=scan.nextBoolean();
				if(a==true) {
					fw.close();
				}
				else if(a==false)  {
					System.out.println("The Data is not Stored");
				}
				else {
					System.out.println("please give a Correct input");
				}
				
				System.out.println("The Data You saved you want to see give 1 to skip give 2");
				int b=scan.nextInt();
				if(b==1) {
					try {
						FileReader fr =new FileReader(file);
						BufferedReader br=new BufferedReader(fr);
						String line=br.readLine();
						while(line!=null) {
							System.out.println(line);
							line=br.readLine();
						}
						br.close();
					}
					catch(Exception e) {
						System.out.println(e);
					}
				}
			
		}
		
	}


