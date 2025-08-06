package StringMethodPractice;

public class ToCountVowelsInParticularString {
	public static void main (String[]args) {
		String s= new String("Thanks for coming to the java class.Hope you had fun");
		String values[]=s.split("");
		
		int count=0;
		for (int i=0;i<s.length();i++) {
			if(values[i].toLowerCase().equals("a")||values[i].toLowerCase().equals("e")||values[i].toLowerCase().equals("i")||values[i].toLowerCase().equals("o")||values[i].toLowerCase().equals("u")) {
				count++;
			}
			
		}
		System.out.println(count);
	}

}
