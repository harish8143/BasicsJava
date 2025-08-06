package com.practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

class StudentsList{
	String name;
	int Age;
	String Address;
	StudentsList(String name, int Age,String Address){
		this.name=name;
		this.Age=Age;
		this.Address=Address;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return Age;
	}
	public String getAddress() {
		return Address;
	}
}

public class Serialization {
	public static void main (String[]args) throws IOException {
		StudentsList s1=new StudentsList("Vedansh", 3, "Pragathi Nagar Kphb");
		StudentsList s2=new StudentsList("Advith Ram",8,"Jagitial kothawada");
		
		System.out.println(s1.getName()+s1.getAge()+s1.getAddress());
		System.out.println(s2.getName()+s2.getAge()+s2.getAddress());
		
		String path="E:\\FileHandling/Example.ser";
		File file =new File(path);
		if(!file.exists()) {
			file.createNewFile();
		}
		FileOutputStream fos=new FileOutputStream(file);
		ObjectOutputStream os=new ObjectOutputStream(fos);
		os.writeObject(s1.name);
		os.writeObject(s1.Age);
		os.writeObject(s1.Address);
		os.writeObject(s2.name);
		os.writeObject(s2.Age);
		os.writeObject(s2.Address);
		
		FileInputStream fs=new FileInputStream(file);
		ObjectInputStream ois=new ObjectInputStream(fs);
		try {
			for (int i=0;i<=1;i++) {
				System.out.println("Name :"+ois.readObject());
				System.out.println("Age :"+ois.readObject());
				System.out.println("Address :"+ois.readObject());
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
