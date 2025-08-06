package com.RevisingofAllTheConcepts;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

class studentsInformation{
	String Name;
	int Age;
	
	studentsInformation(String Name, int Age){
		this.Name=Name;
		this.Age=Age;
	}
	
	public String getName() {
		return Name;
	}
	public int getAge() {
		return Age;
	}
}
public class PracticingSerialization {
	public static void main (String[]args) throws ClassNotFoundException {
		studentsInformation s1 =new studentsInformation("Asshu", 3);
		studentsInformation s2 =new studentsInformation("Advith Ram Patel", 10);
		System.out.println(s1.getName());
		System.out.println(s1.getAge());
		
		String path="E:\\FileHandling/serialization.ser";
		File file =new File (path);
		
		 try {
			 if(!file.exists()) {
			    file.createNewFile();
			 }
			 FileOutputStream fs =new FileOutputStream(file);
			 ObjectOutputStream os=new ObjectOutputStream(fs);
			 os.writeObject(s1.Name);
			 os.writeObject(s1.Age);
			 
			 
			 FileInputStream is=new FileInputStream(file);
			 ObjectInputStream input=new ObjectInputStream(is);
			 
			 System.out.println("Name :"+input.readObject());
			 System.out.println("Age :"+input.readObject());
		} 
			 catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
		
	}

}
