package Assignments;

public class CountingSpace {
	public static void main (String[]args) {
		String s="Hello This is Harish welcome You";
		String value[]=s.split("");
		int count=0;
		for(int i=0;i<value.length;i++) {
			if(value[i].equals(" ")) {
				count++;
			}
		}
		System.out.println(count);
	}

}
