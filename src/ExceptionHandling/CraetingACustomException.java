package ExceptionHandling;

class customException extends Throwable{
	
	public String message;
//	public  customException(String message) {
//		this.message="message";
//	}
	public customException(String message) {
		// TODO Auto-generated constructor stub
		this.message="message";
	}
	public String getMessage() {
		
		return message;
	}
}

public class CraetingACustomException {
	public static void main (String[]args) {
		int a=9;
		int b=0;
		try {
			if(b==0) {
				throw new customException("There is a Error due to zero");
			}
			System.out.println(a/b);
		}
		catch(customException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("This is at the line from 20 to 32");
		}
	}

}
