package com.practice;

import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReader {
	public static void main (String[]args) {
		InputStreamReader reader =new InputStreamReader(System.in);
		try {
			int data=reader.read();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
