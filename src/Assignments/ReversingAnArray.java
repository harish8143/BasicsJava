package Assignments;

import java.util.Scanner;

public class ReversingAnArray {

	    public static void main(String[] args) {
	        int[] arr = {1, 2, 3, 4, 5}; // Original array
	        System.out.println("Original Array:");
	        printArray(arr);

	        // Reversing the array without using extra space
	        reverseArray(arr);

	        System.out.println("\nReversed Array:");
	        printArray(arr);
	    }

	    // Method to reverse the array without using extra space
	    private static void reverseArray(int[] arr) {
	        int start = 0; // Starting index of the array
	        int end = arr.length - 1; // Ending index of the array

	        // Loop until start index is less than end index
	        while (start < end) {
	            // Swap elements at start and end indices
	            arr[start] = arr[start] + arr[end];
	            arr[end] = arr[start] - arr[end];
	            arr[start] = arr[start] - arr[end];
	            
	            // Move to the next pair of elements
	            start++;
	            end--;
	        }
	    }

	    // Utility method to print the array
	    private static void printArray(int[] arr) {
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	        System.out.println();
	    }
	}



