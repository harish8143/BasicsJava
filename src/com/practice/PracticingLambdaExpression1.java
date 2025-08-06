package com.practice;

interface flat{
	public void square();
}

public class PracticingLambdaExpression1 {
	public static void main (String[]args) {
		flat f=()->{
			System.out.println("inside the square method Using Lambda Expression");
		};
		f.square();
	}

}
