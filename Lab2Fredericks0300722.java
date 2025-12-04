/*
Course: COMP 1120L WI02, 2023
Lab 2
Author: Nathan Fredericks
Student ID: 0300722
email address: 0300722f@acadiau.ca
Date: 2023-01-18
I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty. 
*/

import java.util.Scanner;

public class Lab2Fredericks0300722 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter temperature in Fahrenheit");
        int f = scan.nextInt();
        System.out.println("Please enter the pressure in pascal");
        int pas = scan.nextInt();
        double c = (f - 32) * (5.0/9.0);
        double psi = pas / 6895.0;
        System.out.println("The temperature in Celsius is " + c);
        System.out.println("The pressure in PSI is " + psi);
    }
}
