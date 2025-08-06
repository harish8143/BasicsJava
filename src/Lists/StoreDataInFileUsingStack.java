package Lists;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

class Student1{
	String name;
	int age;
	String Email;
	String gender;
	String Address;
}

public class StoreDataInFileUsingStack {
	public static void save(List <Student1> students) {
		System.out.println("Enter your Sucessfully");
		String path="E:\\FileHandling/fifth.txt";
		File file =new File(path);
		try {
			if(!file.exists()) {
				file.createNewFile();
			}
			else {
			    FileWriter fw=new FileWriter(file);
			    for (Student1 s: students) {
			    	fw.write(s.name+" "+s.age+" "+s.Address+" "+s.Email+" "+s.gender+"\n");
			    }
			    fw.close();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void main (String[]args) {
		List <Student1> l=new LinkedList();
		Student1 s1 =new Student1();
		Student1 s2 =new Student1();
		Student1 s3 =new Student1();
		
		s1.name="Harish";
		s1.age=20;
		s1.Email="no Where@gmail.com";
		s1.Address="No Where";
		s1.gender="Male";
		
		s2.name="Princy";
		s2.age=10;
		s2.Email="dontKnow@gmail.com";
		s2.Address="Some Where";
		s2.gender="Female";
		
		s3.name="Asshu";
		s3.age=3;
		s3.Email="Processor@gmail.com";
		s3.Address="Near Processor";
		s3.gender="Male";
		
		l.add(s3);
		l.add(s2);
		l.add(s1);
		save(l);
	}

}
