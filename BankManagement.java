package Hcl_Assignment1;
import java.util.Scanner;
 public class BankManagement {
        int accNo;
        String name;
        double balance;

        void createAccount(int a, String n, double b) {
            accNo = a;
            name = n;
            balance = b;
        }

        void deposit(double amt) {
            if (amt <= 0)
                throw new IllegalArgumentException("Invalid amount");
            balance += amt;
            System.out.println("Amount Deposited");
        }

        void withdraw(double amt) {
            if (amt > balance)
                throw new ArithmeticException("Insufficient Balance");
            balance -= amt;
            System.out.println("Amount Withdrawn");
        }

        void showBalance() {
            System.out.println("Balance: " + balance);
        }

        void showDetails() {
            System.out.println("Account No: " + accNo);
            System.out.println("Name: " + name);
            System.out.println("Balance: " + balance);
        }
    }

     class SimpleBank {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            BankManagement b = new BankManagement();

            System.out.print("Enter Account No: ");
            int acc = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            double bal = sc.nextDouble();

            b.createAccount(acc, name, bal);

            int ch;
            do {
                System.out.println("\n1.Deposit 2.Withdraw 3.Balance 4.Details 5.Exit");
                System.out.print("Choice: ");
                ch = sc.nextInt();

                try {
                    if (ch == 1) {
                        b.deposit(sc.nextDouble());
                    } else if (ch == 2) {
                        b.withdraw(sc.nextDouble());
                    } else if (ch == 3) {
                        b.showBalance();
                    } else if (ch == 4) {
                        b.showDetails();
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } while (ch != 5);
        }
    }

