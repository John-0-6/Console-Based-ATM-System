import java.text.DecimalFormat;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
  public static void main(String[] args){
    System.out.println("""
      ~~~~~~~~~~~
      ATM System
      ~~~~~~~~~~~""");

    Scanner scanner = new Scanner(System.in);
    DecimalFormat df = new DecimalFormat("#,##0.00");
    double balance = 0;

    boolean running = true;

    while(running){
      try{
        System.out.println("\n1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch(choice){
          case 1:
            checkBalance(balance, df);
            break;

          case 2:
            balance = deposit(scanner, balance, df);
            break;

          case 3:
            balance = withdraw(scanner, balance, df);
            break;

          case 4:
            running = false;
            System.out.println("\nExiting Program...");
            break;

          default:
            System.out.println("--- Invalid Input (1, 2, 3, or 4 ONLY) ---");
        }
      }
      catch(InputMismatchException e){
        System.out.println("--- Invalid Input (1, 2, 3, or 4 ONLY) ---");
        scanner.nextLine();
      }
    }

    scanner.close();

  }

  public static void checkBalance(double balance, DecimalFormat df){

    System.out.println("₱" + df.format(balance));

    if (balance == 0) {
      System.out.println("--- You have no balance ---");
    }
  }

  public static double deposit(Scanner scanner, double balance, DecimalFormat df){

    while(true){
      try{
        System.out.println("\nEnter 0 to go back");
        System.out.print("Enter Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        if(amount == 0){
          return balance;
        }
        else if (amount < 0) {
          System.out.println("--- Amount cannot be negative ---");
        }
        else {
          balance += amount;
          System.out.println("--- Deposit successful ---");
          System.out.println("New Balance: ₱" + df.format(balance));
        }
      }
      catch(InputMismatchException e){
        System.out.println("--- Invalid Input ---");
        scanner.nextLine();
      }
    }
  }

  public static double withdraw(Scanner scanner, double balance, DecimalFormat df){

    while(true){
      try {
        if(balance == 0){
          System.out.println("--- You have no balance ---");
          return balance;
        }

        System.out.println("\nEnter 0 to go back");
        System.out.print("Enter Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        if(amount == 0){
          return balance;
        }

        else if (amount < 0) {
          System.out.println("--- Amount cannot be negative ---");
        } else if (amount > balance) {
          System.out.println("--- Not enough balance ---");
        } else {
          balance -= amount;
          System.out.println("--- Withdraw successful ---");
          System.out.println("New Balance: ₱" + df.format(balance));
          return balance;
        }
      }
      catch(InputMismatchException e){
        System.out.println("--- Invalid Input ---");
        scanner.nextLine();
      }
    }
  }
}