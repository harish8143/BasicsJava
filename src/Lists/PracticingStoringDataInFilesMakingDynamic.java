package Lists;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

class student{
	String name;
	int age;
	String Email;
	String Address;
	String gender;
}

public class PracticingStoringDataInFilesMakingDynamic {
	public static void save(List <student> students) {
		Scanner scan =new Scanner (System.in);
		String path="E:\\FileHandling/sixth.txt";
		File file =new File(path);
		
		try {
			file.createNewFile();
			if(!file.exists()) {
				file.createNewFile();
			}
			
				FileWriter writer=new FileWriter(file);
				System.out.println("This is Working");
				for (student s:students) {
					writer.write(s.name+" "+s.age+" "+s.Email+" "+s.Address+" "+s.gender+"\n");
				}
				System.out.println("The Data You Entered If You store enter 0.If not 1");
				int a=scan.nextInt();
				
				if( a==0) {
					writer.close();
				}
				else if(a==1) {
					System.out.println("The Data is Not Stored");
				}
				else {
					System.out.println("Enter a Valid input");
				}
				
				System.out.println("The Data You Entered if you to read enter true if not false");
				
				boolean b=scan.nextBoolean();
				
				if(b==true) {
					FileReader reader =new FileReader(file);
					BufferedReader br=new BufferedReader(reader);
					String line=br.readLine();
					System.out.println(line);
					br.close();
				}

				else if(b==false) {
					System.out.println("The Data  you entered you are not reading ");
				}
				else {
					System.out.println("Enter the valid input");
				}
				System.out.println("This is Working");
			
			
		} 
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	public static void main  (String[]args) {
		Scanner scan =new Scanner (System.in);
		List <student> l =new LinkedList();
		student s1=new student();
//		student s2=new student();
//		student s3=new student();
		System.out.println("Enter Your Name :");
		s1.name=scan.nextLine();
		System.out.println("Enter your Age :");
		s1.age=scan.nextInt();
		System.out.println("Enter your Email");
		s1.Email=scan.nextLine();
		System.out.println("Enter Your Address");
		s1.Address=scan.nextLine();
		System.out.println("Enter Your Gender");
		s1.gender=scan.next();
		
//		s2.name="Asshu";
//		s2.age=3;
//		s2.Address="Near Processor";
//		s2.Email="processor@gmail.com";
//		s2.gender="male";
//		
//		s3.name="Princy";
//		s3.age=10;
//		s3.Address="Kphb";
//		s3.Email="kphb@gmail.com";
//		s3.gender="Female";
		
		
//		l.add(s3);
//		l.add(s2);
		l.add(s1);
		save(l);
		
		
		
	}

}
