package StringMethods;

public class SplitMethods {
	public static void main (String[]args) {
		
		String name1=new String("Thanks Hello For Coming");
		String name2=new String("Hello");
		
		String array[]=name1.split(" ");
		for (String i:array) {
			System.out.println(i);
		}
		
		String a[]=name1.split("F");
//		it will Exclude "T" from the Array
		for (String i:a) {
			System.out.println(i);
		}
		
		String b[]=name1.split(name2);
		for(String i:b) {
			System.out.println(i);
		}
		
		String array1[]=name1.split("");
		for (String j:array1) {
			System.out.println(j);
		}
		String array2[]=name1.split("T");
		for (String j:array2) {
			System.out.println(j);
		}
	}

}
