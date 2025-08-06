package Assignments;

public class Vowels {
	public static void main (String[]args) {
		String s="Harish This is me";
		String value[]=s.split("");
		int count=0;
		for(int  i=0;i<value.length;i++) {
			char ch=s.charAt(i);
			if(ch=='a' || ch=='e' ||ch=='i'||ch=='o'||ch=='u') {
				count++;
			}
		}
		System.out.println(count);
	}

}
