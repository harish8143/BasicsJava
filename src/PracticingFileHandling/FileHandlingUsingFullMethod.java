package PracticingFileHandling;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandlingUsingFullMethod {
	
	public static void main (String[]args) throws IOException {
		Scanner scan = new Scanner (System.in);
		String path ="E:\\FileHandling/second.txt";

		File file =new File(path);
		
			if(file.exists()) {
			file.createNewFile();
			}
			String name;
			int age;
			System.out.println("Enter Your Name :");
			name=scan.nextLine();
			System.out.println("Enter Your Age");
			age=scan.nextInt();
			
			FileWriter writer=new FileWriter(file);
			writer.write("Name :"+name);
			writer.write("\nAge :"+age);
			System.out.println("Your Input Sucessfully Submitted");
			System.out.println("If You Want to Save give true if Dont false");
			boolean save =scan.nextBoolean();
			if(save ==true) {
				writer.close();	
			}
			else if(save==false) {
				System.out.println("The Data you Inserted is Not Saved");
			}
			else {
				System.out.println("please Enter Correct input");
			}
			System.out.println("The Data Which is Saved you want to see:");
			System.out.println("Give a if not b");
			
			try {
				System.out.println("This is inside the try block");
				FileReader fr = new FileReader(file);
				BufferedReader br = new BufferedReader(fr);
				
				System.out.println("Do you want to show data : \n 1 to show \n 2 to skip");
				Integer a = scan.nextInt();
				
				if(a == 1) {
					String line = br.readLine();
					while(line != null) {
						System.out.println(line);
						line = br.readLine();
					}
				}
				else {
					System.out.println("Thank you \n");
				}
					
			}
			catch(Exception e) {
				System.out.println("input type Not able to read" + e);
				
			}
		
	}

}
