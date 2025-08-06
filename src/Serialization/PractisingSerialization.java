package Serialization;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

class students{
	public String name;
	public int age;
	students(String name,int age){
		this.name=name;
		this.age=age;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}	
}

public class PractisingSerialization {
	public static void main (String[]args) throws ClassNotFoundException {
		students s1=new students("Harish", 20);
		students s2=new students("Asshu",10);
		System.out.println(s1.getName()); 
		System.out.println(s1.getAge());
		String path="E:\\FileHandling/Fourth.ser";
		File file =new File(path);
		try {
			if(!file.exists()) {
				file.createNewFile();
			}
			FileOutputStream fs=new FileOutputStream(file);
			ObjectOutputStream os=new ObjectOutputStream(fs);
			os.writeObject(s1.name);
			os.writeObject(s1.age);
			
			FileInputStream is=new FileInputStream(file);
			ObjectInputStream input=new ObjectInputStream(is);
			System.out.println("Name"+input.readObject());
			System.out.println("Age :"+input.readObject());
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
