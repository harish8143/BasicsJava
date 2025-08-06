package Static;

class Constructor{
      
	String name;
	 Constructor() {
	 System.out.println("This is Empty Constructor Class");  	
	}	
	 Constructor(String name){
		 this.name=name;
	 }
	 public String getName() {
		 return name;
	 }
}

public class ThisKeyword {
	public static void main (String[]args) {
		Constructor c= new Constructor("Harish");
		System.out.println(c.getName());
		}

}
