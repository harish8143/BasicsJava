package com.RevisingofAllTheConcepts;

import java.io.IOException;
import java.io.InputStreamReader;

public class PracticingInputStreamReader {
	public static void main (String[]args) {
		int data;
		InputStreamReader reader =new InputStreamReader(System.in);
		try {
			System.out.println("Enter the input :");
			data=reader.read();
			System.out.println(data);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
	}

}
