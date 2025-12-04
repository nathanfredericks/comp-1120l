/*
Course: COMP 1120L WI02, 2023
Lab 3
Author: Nathan Fredericks
Student ID: 0300722
email address: 0300722f@acadiau.ca
Date: 2023-01-25
I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.util.Random;
import java.util.Scanner;

public class Lab3Fredericks0300722 {
    public static void main(String[] args) {
        Random generator = new Random();
        int myNum = generator.nextInt(8) + 2;
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter an offset");
        int offset = scan.nextInt();
        System.out.println("Please enter a range");
        int range = scan.nextInt();
        int max = offset + range;
        int yourNum = generator.nextInt(max) + offset;
        System.out.println("My number is " + myNum);
        System.out.println("Your number is " + yourNum);
    }
}
