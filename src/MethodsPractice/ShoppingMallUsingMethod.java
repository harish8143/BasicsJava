package MethodsPractice;

class items{
    void greet() {
    	System.out.println("Please Enter the Time : ");
    }
    
    String message(int time) {
    	if( time>12) {
    		return "Good AfterNoon";
    	}
    	else {
    		return "Good Morning";
    	}
    }
    
	void catalog() {
		System.out.println("These is the Product Catalog :");
		System.out.println("Select Your Requirements :");
		System.out.println("Select \n  1.Mens Section \n  2.Womes Section \n  3.Kids Section");
	}
	
	String section(int gender) {
		if( gender==1) {
			return "Welcome to Mens Section";
		}
		else if(gender==2) {
			return "Welcome to Womens Section";
		}
		else if (gender==3) {
			return "Welcome to Kids Section";
		}
		else {
			return "Please Select the Proper Section";
		}
	}
	
	void opinion() {
		System.out.println("Do you want to Continue Shopping OR You will go to Billing :");
		System.out.println("Press 1.For Continue Shopping \n      2.For Billing");
	}
	
	String end(int shopping) {
		if (shopping==1) {
			return "You can Still Continue your Shopping";
		}
		else if(shopping==2) {
			return "Are you a Premium User? press  1.Premium User \n                               2.Normal User";
		}
		else {
			return "Invalid ";
		}
	}
	
	String type(int user) {
		if(user==1) {
			return "The Total Bill is 1000*3=2500";
		}
		else if(user==2) {
			return "The Total Bill is 3000";
		}
		else {
			return "Please Select Correct User";
		}
	}
}

public class ShoppingMallUsingMethod {
	public static void main (String[]args) {
		items it = new items ();
		it.greet();
	    String result=it.message(15);
	    System.out.println(result);
	    it.catalog();
	    String result1=it.section(3);
	    System.out.println(result1);
	    it.opinion();
	    String result3=it.end(2);
	    System.out.println(result3);
	    String result4=it.type(2);
	    System.out.println(result4);
		
	}

}
