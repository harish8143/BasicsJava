package Assignments;

public class Rev {
	public static void main (String[]args) {
		String s="Hello this is Teks";
		String rev="";
		for (int i=0;i<s.length();i++) {
			rev=s.charAt(i)+rev;
		}
		System.out.println(rev);
	}

}
