package StringMethodPractice;

public class ReversingOfAString {
	public static void main (String[]args) {
		String name=new String ("Thanks for coming to the java class .Hope you had fun !");
		String array[]=name.split(" ");
		String revString=" ";
		for (int i=array.length-1;i>=0;i--) {
			revString +=array[i]+" ";
		}
		System.out.println(revString);
	}

}
