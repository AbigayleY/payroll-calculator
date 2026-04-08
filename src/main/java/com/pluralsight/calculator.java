package com.pluralsight;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
/*Create a Java application named payroll-calculator that prompts the user to enter:
− their name
− their hours worked (a floating point number)
− their pay rate (a floating point number) Calculate their gross pay.
Display the employee's name and their gross pay.
 */

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.next();

        System.out.print("Enter your hours worked: ");
        float hoursWorked = scanner.nextFloat();

        System.out.print("Enter your pay rate: ");
        float bankBalance = scanner.nextFloat();


        double totalGross;
        totalGross = hoursWorked * bankBalance;

        System.out.print("Hello " + name + "your gross pay is:  $" + totalGross);

    }
}
