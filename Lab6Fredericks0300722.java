/*
Course: COMP 1120L WI02, 2023
Lab 6
Author: Nathan Fredericks
Student ID: 0300722
email address: 0300722f@acadiau.ca
Date: 2023-02-13
I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.util.Scanner;

public class Lab6Fredericks0300722 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("How many rounds?");
        String numRoundsStr = scan.nextLine();
        int numRounds = Integer.parseInt(numRoundsStr);
        System.out.println("How many messages?");
        String numMessagesStr = scan.nextLine();
        int numMessages = Integer.parseInt(numMessagesStr);
        System.out.println("Opening and closing?");
        String openCloseMessage = scan.nextLine();
        for (int i = 0; i < numRounds; i++) {
            boolean isRoundEven = i % 2 == 0;
            System.out.println(openCloseMessage);
            int counter = 0;
            for (int j = 0; j < numMessages; j++) {
                if (counter % 2 == 0) {
                    System.out.println(isRoundEven ? "--H--" : "==N==");
                } else {
                    System.out.println(isRoundEven ? "++I++": "**X**");
                }
                counter++;
            }
            System.out.println(openCloseMessage);
        }
    }
}
