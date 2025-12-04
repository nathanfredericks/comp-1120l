/*
Course: COMP 1120L WI02, 2023
Lab 11
Author: Nathan Fredericks
Student ID: 0300722
email address: 0300722f@acadiau.ca
Date: 2023-03-30
I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.util.Scanner;

public class Lab11Fredericks0300722 {
    public static void main(String[] args) throws TooLongStringException {
        System.out.println("Please enter a list of strings, seperated by a newline");
        Scanner scan = new Scanner(System.in);
        while (true) {
            try {
                String input = scan.nextLine();
                if (input.equalsIgnoreCase("FINISHED")) break;
                if (input.length() > 12) {
                    throw new TooLongStringException("I'm sorry, we have memory issues here");
                }
            } catch (TooLongStringException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
