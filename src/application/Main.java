package application;

import domain.entities.Account;
import domain.exceptions.DomainException;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter account data:");

            System.out.print("Number: ");
            int number = sc.nextInt();
            sc.nextLine();

            System.out.print("Holder: ");
            String holder = sc.nextLine();

            System.out.print("Initial balance: ");
            double initialBalance = sc.nextDouble();
            sc.nextLine();

            System.out.print("Withdraw limit: ");
            double withdrawLimit = sc.nextDouble();
            sc.nextLine();

            Account account = new Account(number, holder, initialBalance, withdrawLimit);

            System.out.println();

            System.out.print("Enter the amount for withdraw: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            account.withdraw(amount);
            System.out.println("New balance: " + account.getBalance());
        } catch (DomainException e) {
            System.out.println("Withdraw error: " + e.getMessage());
        }

    }
}
