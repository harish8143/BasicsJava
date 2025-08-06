package AnonymousClasses;

interface College{
	 static String collegeName="Sri parayana College";
     public void getBranch();
     public void timings();
}

public class PracticingAnonymous {
	public static void main (String[]args) {
		College c=new College() {

			@Override
			public void getBranch() {
				// TODO Auto-generated method stub
				System.out.println("This is the Branch located in Hitech City");
			}

			@Override
			public void timings() {
				// TODO Auto-generated method stub
				System.out.println("Institute will starts from 10am And closes at 6pm");
			}
		};
		c.getBranch();
		c.timings();
	}

	
}
