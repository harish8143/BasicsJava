package com.practice;

public class SwitchStatement2 {
	public static void main (String[]args) {
		
		boolean selected,waiting=false;
		String positionSelected,name="Harish";
		char position ='t';
		selected =false;
		waiting=true;
		
		
		
		if(selected) {
			switch(position) {
			case 'i' :
				positionSelected ="Intern";
				System.out.println("Congrats !"+name+ "You are Selected"+positionSelected);
				break;
			case 't' :
				positionSelected ="Trainee";
				System.out.println(name+"You are Selected As a"+positionSelected);
			}
			
		}
		else if(waiting) {
			System.out.println("You are in Waiting");
			
		}
		else {
			System.out.println("You are Rejected");
		}
		
	}

}
