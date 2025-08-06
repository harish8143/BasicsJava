package com.telusko;

import java.util.Scanner;

public class ForLoop {
	public static void main(String[]args) {
		int i=1;
			
		int result=0;
		
		for (i=1 ; i<=50 ; i++) {
			result=result++;
		}
		System.out.println(result);
		for(i=1;i<=50;i++) {
			if(i%2==0) {
				result+=i;
			}	
		}
		System.out.println(result);
		
		
	}

}
