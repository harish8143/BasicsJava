package Assignments;

public class CountingSpaces {
	public static void main (String[]args) {
		String s=new String("Hello welcome to office");
		String val[]=s.split("");
		int count=0;
		for (int i=0;i<val.length;i++) {
			if(val[i].equals(" ")) {
				count++;
			}
		}
		System.out.println(count);
		
	}

}
