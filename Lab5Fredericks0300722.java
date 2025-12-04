/*
Course: COMP 1120L WI02, 2023
Lab 5
Author: Nathan Fredericks
Student ID: 0300722
email address: 0300722f@acadiau.ca
Date: 2023-02-09
I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.util.ArrayList;
import java.util.Scanner;

public class Lab5Fredericks0300722 {
    // Delete a computer from a Computer ArrayList
    private static void deleteComputer(ArrayList<Computer> computers, int index) {
        computers.remove(index);
    }

    // Print the fleet of computers from a Computer ArrayList
    private static void printFleet(ArrayList<Computer> computers) {
        // Loop over computers in the ArrayList and print them to the console
        for (Computer computer : computers) {
            System.out.println(computer);
        }
    }

    public static void main(String[] args) {
        // Initialize three computers
        Computer computer1 = new Computer(8, 512, 4, "Pink");
        Computer computer2 = new Computer(4, 1024, 8, "Green");
        Computer computer3 = new Computer(16, 2048, 5, "Blue");

        // Create an ArrayList and add the computers, then print the fleet
        ArrayList<Computer> computers = new ArrayList<>();
        computers.add(computer1);
        computers.add(computer2);
        computers.add(computer3);
        printFleet(computers);

        // Ask the user which computer to delete
        Scanner scan = new Scanner(System.in);
        System.out.println("Which computer would you like to delete?");
        System.out.println("1, 2, or 3?");
        int computerToDelete = scan.nextInt();

        // Delete the computer, then print the fleet
        deleteComputer(computers, computerToDelete - 1); // Since the index starts at zero, minus one from the input given by the user
        printFleet(computers);
    }
}
