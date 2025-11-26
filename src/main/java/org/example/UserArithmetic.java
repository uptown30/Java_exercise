package org.example;

import java.util.Scanner;

public class UserArithmetic {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        System.out.println("Sum = " + (num1 + num2));
        System.out.println("Multiplication = " + (num1 * num2));

        if (num2 != 0) {
            System.out.println("Division = " + (num1 / num2));
        } else {
            System.out.println("Division = Error (cannot divide by zero)");
        }

        System.out.println("Subtraction = " + (num1 - num2));

        scanner.close();
    }
}
