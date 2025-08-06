package com.practice;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BudderedReaderInput {
	public static void main (String[]args) {
		String data;
		try {
		InputStreamReader reader =new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(reader);
		data=br.readLine();
		System.out.println(data);
		br.close();
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}

}
