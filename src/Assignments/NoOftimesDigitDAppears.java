package Assignments;

public class NoOftimesDigitDAppears {
	public static void main (String[]args) {
		String name=new String("Dont allow.Dont Use");
		String array[]=name.split("");
		
		int count=0;
		for (int i=0;i<array.length;i++) {
			if(array[i]=="d") {
				count++;
			}
		}
		System.out.println("This is the number :"+count);
		
	}
	

}
