package com.RevisingofAllTheConcepts;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PracticingBufferReader {
	public static void main (String[]args) throws IOException {
		String data;
		InputStreamReader reader =new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(reader);
		try {
			System.out.println("Enter the Deatils :");
			data=br.readLine();
			System.out.println(data);
		} 
		catch (IOException e) {
			
			e.printStackTrace();
		}
		br.close();
	}

}
