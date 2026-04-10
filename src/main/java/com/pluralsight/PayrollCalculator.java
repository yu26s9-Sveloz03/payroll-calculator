package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(){

        Scanner scanner = new Scanner(System.in);
        String name;
        float hoursWorked;
        float payRate;
        float grossPay;

        name = getName();

        hoursWorked = getHours();

        payRate = getRate();

        grossPay = grossPay(hoursWorked,payRate);

        System.out.println(name + ", your gross pay is $" + String.format("%.2f",grossPay));
    }

    public static Float grossPay(float hoursWorked, float payRate){
        float totalPay;
        if (hoursWorked > 40) {
            float overtimeHours = hoursWorked - 40;
            float overtimePay = overtimeHours * payRate * 1.5f;
            totalPay = payRate * 40 + overtimePay;
        } else {
            totalPay = hoursWorked * payRate;
        }
        return totalPay;
    }

    public static String getName(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("What is your name: ");
        return scanner.nextLine();
    }

    public static Float getHours(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("How many hours did you work: ");
        return scanner.nextFloat();
    }

    public static Float getRate(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("What is your pay rate: ");
        return scanner.nextFloat();

    }
}
