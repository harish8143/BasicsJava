package com.practice;

import java.util.Scanner;

public class ShoppingMallUsingWhileLoop {
	public static void main (String[]args) {
		int time;
		boolean choice;
		int selection;
		int select;
		int end;
		double bill=10000;
		int user;
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter the Time:");
		time=scan.nextInt();
		if (time>11 && time<23) {
			System.out.println("Welcome Sir/Madam...Good Evening");
		}
		else {
			System.out.println("Welcome Sir/Madam..Good Morning");
		}
		while(true) {
			System.out.println("============================================================");
			System.out.println("Please Have a Look into Catalog :");
			System.out.println("Select 1 for Men's Section OR Select 2 for Women's Section:");
			System.out.println("=============================================================");
			selection=scan.nextInt();
			if(selection ==1) {
				System.out.println("======================================================");
				System.out.println("Welcome to Men's Section...!"+"These are the Available items:");
				System.out.println("pants\n"+"shirts\n"+"Shoes\n"+"watches");
				System.out.println("=======================================================");
			}
			else if(selection==2) {
				System.out.println("===========================================================");
				System.out.println("Welcome to Women's Section..!"+"These are the available items:");
				System.out.println("Sarees\n"+"Kurtas\n"+"HandBags");
				System.out.println("================================================================");
			}
			else {
				System.out.println("============================================");
				System.out.println("Please enter valid input OR visit Kids Section");
				System.out.println("=============================================");
			}
			System.out.println("Do You like to enter into kids Section choose true for yes and False for no");
			choice=scan.nextBoolean();
			if(choice=true) {
				System.out.println("================================================");
				System.out.println("Welcome to Kids Section");
				System.out.println("The Available Categories in the kids Section are:");
				System.out.println("==================================================");
				System.out.println("Boys\n"+"Girls\n"+"Infants");
				System.out.println("===================================================");
				System.out.println("Please Select 1 for Boys Section or Select 2 for Girls or Select 3 for Infants");
				
				
				select=scan.nextInt();
				if(select==1) {
					System.out.println("========================================================");
					System.out.println("You are Welcome..!To have a look on Accessories available for Boys");
					System.out.println("Shorts\n"+"Tshirts\n"+"Watches");
					System.out.println("========================================================");
				}
				else if(select==2) {
					System.out.println("====================================================");
					System.out.println("Welcome To kids Girls Section");
					System.out.println("Froks\n"+"Lehangas\n"+"FootWear");
					System.out.println("=====================================================");
				}
				else if(select==3) {
					System.out.println("=====================================================");
					System.out.println("Explore comfortable and Infants Friendly product in this section:");
					System.out.println("Shower Towels\n"+"Socks\n"+"Sweater");
				}
				else {
					System.out.println("We don't have the section you are Looking for :");
				}
			}
			System.out.println("Done with the Shopping..?if Yes go for the Billing Or Continue Shopping");
			System.out.println("select 1 for Billing and select 2 for shopping");
			end=scan.nextInt();
			if(end==2) {
				System.out.println("You can still continue your Shopping ");
			}
			else if(end==1) {
				System.out.println("Are you Premium User? Select 1 if yes or 0 for No");
				user=scan.nextInt();
				if(user==1) {
					System.out.println("Your TotalBill is :"+(bill*(0.3)));
					System.out.println("Thanks for Visiting...!Plaese Visit Again Happy Shopping");
				}
				else {
					System.out.println("Your bill is :"+bill);
					System.out.println("Thanks for Visiting...!Plaese Visit Again Happy Shopping");
				}
				break;
			}
			
			
		}
	}

}
