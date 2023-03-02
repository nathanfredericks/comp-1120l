/*
Course: COMP 1120L WI02, 2023
Lab 7
Author: Nathan Fredericks
Student ID: 0300722
email address: 0300722f@acadiau.ca
Date: 2023-03-01
I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.util.Scanner;
import java.util.Random;

public class Lab7Fredericks0300722 {
    public static void main(String[] args) {
        final String[] notes = {"A", "B", "C", "D", "E", "F", "G"};
        System.out.println("Let's write a song");
        String song = "";
        String currentNote = "";
        while (!currentNote.equals("X")) {
            System.out.println("Please enter a music note letter: {A, B, C, D, E, F, G}. Enter 'X' to quit with a random note.");
            Scanner scan = new Scanner(System.in);
            currentNote = scan.nextLine();
            switch (currentNote) {
                case "A", "B", "C", "D", "E", "F", "G" -> song += currentNote;
                default -> {
                    Random generator = new Random();
                    int note = generator.nextInt(notes.length);
                    song += notes[note];
                }
            }
        }
        System.out.println("Here is your song");
        System.out.println(song);
    }
}
