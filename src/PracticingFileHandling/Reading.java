package PracticingFileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class Reading {
	public static void main (String[]args) throws IOException  {
		
		String path = "C:\\Users\\manju\\OneDrive\\Pictures\\Screenshots\\Documents/first.txt";
		
		
	    
	    try {
	    	FileReader fr = new FileReader (path);
		    BufferedReader br = new BufferedReader(fr);
	    	String line ;
	    	line =br.readLine();
	    	while(line!=null) {
	    	System.out.println(line);
	    	line =br.readLine();
	    	
	    	}
	    	
	    	br.close();
			
			
//	    	
//	    	System.out.println(line);
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   
		
	}
}
