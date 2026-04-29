package org.example;

import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Ask for age
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Calculate years left
        int yearsLeft = 100 - age;

        // Output result
        System.out.println("You have " + yearsLeft + " years until you turn 100.");
    }
}