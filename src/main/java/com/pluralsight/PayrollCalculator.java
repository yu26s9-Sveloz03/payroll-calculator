package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(){

        Scanner scanner = new Scanner(System.in);
        String name;
        float hoursWorked;
        float payRate;
        float grossPay;

        System.out.print("What is your name: ");
        name = scanner.nextLine();
        System.out.print("How many hours did you work: ");
        hoursWorked = scanner.nextFloat();
        scanner.nextLine();
        System.out.print("What is your pay rate: ");
        payRate = scanner.nextFloat();
        scanner.nextLine();

        if (hoursWorked > 40) {
            float overtimeHours = hoursWorked - 40;
            float overtimePay = overtimeHours * payRate * 1.5f;
            grossPay = payRate * 40 + overtimePay;
        } else {
            grossPay = hoursWorked * payRate;
        }
        System.out.println(name + ", your gross pay is $" + String.format("%.2f",grossPay));
    }
}
