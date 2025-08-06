package Assignments;

public class VowelsandConsonants {
	public static void main (String[]args) {
		String s="Hello Welcome to Office";
		int count=0;
		s=s.toLowerCase();
		for (int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				count++;
			}
		}
		System.out.println(count);
	}

}
