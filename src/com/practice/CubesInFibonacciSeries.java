package com.practice;

public class CubesInFibonacciSeries {
	public class FibonacciCubes {
	    public static void main(String[] args) {
	        int n = 10; // You can adjust this value to find cubes in a larger Fibonacci series

	        System.out.println("Cubes in Fibonacci series up to " + n + " terms:");
	        for (int i = 0; i < n; i++) {
	            int fibNumber = fibonacci(i);
	            int cube = fibNumber * fibNumber * fibNumber;

	            System.out.print(cube + " ");
	        }
	    }

	    // Function to calculate the nth Fibonacci number
	    private static int fibonacci(int n) {
	        if (n <= 1) {
	            return n;
	        }

	        int fib = 1, prev = 0;
	        for (int i = 2; i <= n; i++) {
	            int temp = fib;
	            fib = fib + prev;
	            prev = temp;
	        }

	        return fib;
	    }
	}


}
