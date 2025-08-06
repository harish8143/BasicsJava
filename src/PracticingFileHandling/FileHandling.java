package PracticingFileHandling;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;


public class FileHandling {
	public static class Students{
		String name;
		int id;
		String group;
	}
	public static void main (String[]args) {
		String path = "E:\\FileHandling/second.txt";
		Scanner scan = new Scanner (System.in);
		try {
			File file = new File(path);
			
			
				file.createNewFile();		
				FileWriter Writer =new FileWriter(file,true);
				Writer.write("\nHello");
				Writer.write("\nThis is Harish");
			
				Writer.append("\nHope This is  Working");
				Writer.append("\n This is new Content");
				Writer.close();
               
		} 
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		    }
	}

}
