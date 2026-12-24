
package SwitchProblems;

import java.util.Scanner;

public class Atms {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER AMOUNT");
        double amount = sc.nextDouble();

        String s1;

        do {
            System.out.println("\n----- ATM MENU -----");
            System.out.println("Check Balance");
            System.out.println("Deposit");
            System.out.println("Withdraw");
            System.out.println("Exit");

            System.out.println("ENTER ANY SELECTED OPERATION");
            s1 = sc.next();

            switch (s1) {

                case "Check" -> {
                    System.out.println("THE AMOUNT IS " + amount);
                }

                case "Deposit" -> {
                    System.out.println("ENTER DEPOSIT AMOUNT");
                    double b1 = sc.nextDouble();

                    if (b1 > 0) {
                        amount = amount + b1;
                        System.out.println("DEPOSIT SUCCESSFUL");
                        System.out.println("UPDATED BALANCE: " + amount);
                    } else {
                        System.out.println("INVALID DEPOSIT");
                    }
                }

                case "Withdraw" -> {
                    System.out.println("ENTER WITHDRAW AMOUNT");
                    double b2 = sc.nextDouble();

                    if (b2 > 0 && b2 <= amount) {
                        amount = amount - b2;
                        System.out.println("WITHDRAWAL SUCCESSFUL");
                        System.out.println("REMAINING BALANCE: " + amount);
                    } else {
                        System.out.println("INSUFFICIENT BALANCE OR INVALID AMOUNT");
                    }
                }

                case "Exit" -> {
                    System.out.println("FINAL BALANCE: " + amount);
                    System.out.println("EXITING APPLICATION");
                }

                default -> System.out.println("INVALID OPERATION");
            }

        } while (!s1.equals("Exit"));

        sc.close();
    }
}
