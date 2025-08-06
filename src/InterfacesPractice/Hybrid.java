package InterfacesPractice;

interface teks{
	void timings();
	void location();
	
}
interface courses{
	void course();
}

class trainers implements teks,courses{
	public void timings() {
		System.out.println("The Institute will Starts from 9am And closes at 7pm");
	}
	public void location() {
		System.out.println("These is located in Hitech City");
	}
	@Override
	public void course() {
		// TODO Auto-generated method stub
		System.out.println("Java,Python,Sales Force");
	}
}
class students implements teks,courses{

	@Override
	public void course() {
		// TODO Auto-generated method stub
		System.out.println("java");
		
	}

	@Override
	public void timings() {
		// TODO Auto-generated method stub
		System.out.println("The institute will starts from 10am And closes at 6pm");
		
	}

	@Override
	public void location() {
		// TODO Auto-generated method stub
		System.out.println("Hitech city Branch");
		
	}
	
}

class upSkiller extends students{
	
}
class trained extends trainers{
	
}

public class Hybrid {
	public static void main (String[]args) {
		upSkiller us=new upSkiller();
		trained t= new trained();
		
		us.timings();
		us.course();
		us.location();
		t.course();
		t.location();
		t.course();
	}

}
