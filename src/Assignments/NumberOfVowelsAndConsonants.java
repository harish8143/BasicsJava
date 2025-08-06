package Assignments;

public class NumberOfVowelsAndConsonants {
	public static void main (String[]args) {
	String name=new String("Hello thanks for coming to the java class.Hope you had fun");
	String array[]=name.split("");
//	for (String i:array) {
//		System.out.println(i);
//	}
	int count=0;
	int add=0;
	for (int i=0;i<name.length();i++) {
		if(array[i].toLowerCase().equals("a")||
				array[i].toLowerCase().equals("e")||
				array[i].toLowerCase().equals("i")||
				array[i].toLowerCase().equals("o")||
				array[i].toLowerCase().equals("u")) {
			count++;
			
		}
		else {
			add++;
		}
		
	}
	System.out.println("This is the Count of the Vowels"+" "+count);
	System.out.println("This is the Count of the Other Alphabets:"+""+add);
	
	
 }

}
