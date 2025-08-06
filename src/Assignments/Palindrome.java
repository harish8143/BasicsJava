package Assignments;

public class Palindrome {
	public static void main (String[]args) {
		String x="abcdedcba";
		int i=0;
		int j=x.length()-1;
		while(i<j) {
			if(x.charAt(i)!=x.charAt(j)) {
				System.out.println("It is not  a palindrome");
				System.exit(0);
			}
			
			i++;
			j--;
		}
		System.out.println("palindrome");
	}

}
