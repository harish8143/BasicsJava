package com.practice;

import java.util.Scanner;

public class ExamplePrograminHackerRank {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read input until end of file
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            // Split the line into string and integer parts
            String[] parts = line.split(" ");

            // Extract string and integer parts
            String str = parts[0];
            int num = Integer.parseInt(parts[1]);

            // Process the input (you can do whatever you want here)
            System.out.println("String: " + str);
            System.out.println("Integer: " + num);
        }

        scanner.close();
    
}
}


