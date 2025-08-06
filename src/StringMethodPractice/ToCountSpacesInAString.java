package StringMethodPractice;

public class ToCountSpacesInAString {
	public static void main (String[]args) {
		String s=new String("Thanks for Coming to java Class. Hope You had fun");
		String values[]=s.split("");
		
		int count=0;
		for (int i=0 ; i < values.length;i++) {
			if(values[i].equals(" ")) {
				count++;
			}
		}
		System.out.println(count);
	}

}
