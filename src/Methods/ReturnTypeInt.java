package Methods;

 class students{
	 int id;
	public int name(int id) {
		System.out.println("This is the student"+id);
		return id;
	}
}

public class ReturnTypeInt {
	public static void main (String[]args) {
		students st=new students();
		int id=104;
		st.name(id);
		
	}

}
