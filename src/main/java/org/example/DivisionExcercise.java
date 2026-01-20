package org.example;

import java.util.Scanner;
import java.util.InputMismatchException;

public class DivisionExcercise {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Ask the user for two integers
            System.out.print("Enter the first integer(dividend): ");
            int num1 = scanner.nextInt();


            // Ask the user for the second integer
            System.out.print("Enter the second integer(divisor): ");
            int num2 = scanner.nextInt();

            // Perform the division
            int result = num1 / num2;
            System.out.println("The result of " + num1 + " divided by " + num2 + " is: " + result);


        } catch (ArithmeticException e) {
            // Specifically handles division by zero
            System.out.println("Error: Cannot divide by zero.");
        } catch (InputMismatchException e) {
            // Handles cases where the user enters non-integer text
            System.out.println("Error: Please enter valid integers only.");
        } finally {
            scanner.close();
        }
    }
}
