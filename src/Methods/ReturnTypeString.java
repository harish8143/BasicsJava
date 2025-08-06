package Methods;

class School{
	String name;
	public String teacher(String name) {
	 System.out.println(name+" "+"This is the name of Our Teacher");
		return name;
	}
}

public class ReturnTypeString {
	public static void main (String[]args) {
		School s= new School();
		String teacherName="Neeraja";
		s.teacher(teacherName);
	}

}
