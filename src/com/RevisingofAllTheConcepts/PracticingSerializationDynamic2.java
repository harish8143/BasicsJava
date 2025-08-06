package com.RevisingofAllTheConcepts;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

class CollegeInfo{
	String Name;
	String Address;
	int salary;
	
	CollegeInfo(String Name, String Address,int salary){
		this.Name=Name;
		this.Address=Address;
		this.salary=salary;
	}
	
	public String getName() {
		return Name; 
	}
	public String getAddress() {
		return Address;
	}
	public int getsalary() {
		return salary;
	}
}

public class PracticingSerializationDynamic2 {
	public static void main (String[]args) {
		Scanner scan =new  Scanner (System.in);
		CollegeInfo ci=new CollegeInfo(scan.next(),scan.next(),scan.nextInt());
		
		String path ="E:\\FileHandling/serialization2.ser";
		File file =new File (path);
		try {
			if(!file.exists()) {
				file.createNewFile();
			}
			FileOutputStream fs=new FileOutputStream(file);
			ObjectOutputStream  os=new ObjectOutputStream(fs);
			
			os.writeObject(ci.getName());
			
			os.writeObject(ci.getAddress());
			
			os.writeObject(ci.getsalary());
			
			FileInputStream is=new FileInputStream(file);
			ObjectInputStream input=new ObjectInputStream(is);
			
			System.out.println("Name :"+input.readObject());
			System.out.println("Address :"+input.readObject());
			System.out.println("Salary :"+input.readObject());
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}

}
