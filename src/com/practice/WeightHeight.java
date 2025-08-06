package com.practice;
import java.util.Scanner;

public class WeightHeight {
	
           public static void main(String[] args) {
			// TODO Auto-generated method stub
			double w;
			double h;
			double BMI;
			Scanner bmi = new Scanner(System.in);
			System.out.println("Enter Your Weight");
			w=bmi.nextDouble();
			System.out.println("Enter Your Height");
			h=bmi.nextDouble();
			BMI = w/(h*h);
			System.out.println("Your BMI is " + BMI + " Kg/m^2" );
			
		

}
}

