/*
Course: COMP 1120L WI02, 2023
Lab 8
Author: Nathan Fredericks
Student ID: 0300722
email address: 0300722f@acadiau.ca
Date: 2023-03-09
I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.util.Random;

public class Lab8Fredericks0300722 {
    public static void main(String[] args) {
        String[] names = {"Nathan", "Nathaniel", "Nate", "Nat", "Nathanael"};
        int[] numbers = {69, 420, 69420, 999, 69420999};
        System.out.println("My favourite names and numbers:");
        for (int i = 0; i < names.length; i++) {
            int position = i + 1;
            String name = names[i];
            int number = numbers[i];
            System.out.println("In position: " + position);
            System.out.println(name);
            System.out.println(number);
        }
        names[1] = "Frank";
        names[3] = names[3].toUpperCase();
        Random generator = new Random();
        numbers[1] = generator.nextInt(10)-3;
        numbers[2] = numbers[1] + 5;
        System.out.println("My favourite names and numbers after changes:");
        for (int i = names.length - 1; i >= 0; i--) {
            int position = i + 1;
            String name = names[i];
            int number = numbers[i];
            System.out.println("In position: " + position);
            System.out.println(name);
            System.out.println(number);
        }
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        System.out.println("The sum of my favourite numbers is " + sum);
        String firstName = "Z";
        for (String name : names) {
            for (int j = 0; j < name.length(); j++) {
                if (name.toLowerCase().charAt(j) < firstName.toLowerCase().charAt(j)) {
                    firstName = name;
                    break;
                } else if (name.toLowerCase().charAt(j) > firstName.toLowerCase().charAt(j)) {
                    break;
                }
            }
        }
        System.out.println("The first name alphabetically in my favourites is " + firstName);
     }
}
