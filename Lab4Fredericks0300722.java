/*
Course: COMP 1120L WI02, 2023
Lab 4
Author: Nathan Fredericks
Student ID: 0300722
email address: 0300722f@acadiau.ca
Date: 2023-02-01
I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.util.Scanner;

public class Lab4Fredericks0300722 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your first integer");
        int num1 = scan.nextInt();
        System.out.println("Enter your second integer");
        int num2 = scan.nextInt();
        if (num1 > num2) {
            System.out.println("First number was bigger");
        } else if (num2 >= (num1 * 2)) {
            System.out.println("Second number was WAY bigger");
        } else if ((num2 - num1) == 2) {
            System.out.println("Second number was a little bigger");
        } else if ((num2 - num1) == 1) {
            System.out.println("Second number is bigger");
        } else if (num1 == num2) {
            System.out.println("Turns out the numbers are the same");
        }
    }
}
