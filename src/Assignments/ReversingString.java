package Assignments;

public class ReversingString {
	public static void main (String[]args) {
		String a="Hello welcome to Java";
		String rev="";
		for (int i=0;i<a.length();i++) {
			 rev=a.charAt(i)+rev;
		}
		System.out.println(rev);
	}

}
