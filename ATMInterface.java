// import java.util.Scanner;

// // Class representing the user's bank account
// class BankAccount {
//     private double balance;

//     public BankAccount(double initialBalance) {
//         balance = initialBalance;
//     }

//     public double getBalance() {
//         return balance;
//     }

//     public boolean withdraw(double amount) {
//         if (amount > 0 && amount <= balance) {
//             balance -= amount;
//             return true;
//         } else {
//             return false;
//         }
//     }

//     public void deposit(double amount) {
//         if (amount > 0) {
//             balance += amount;
//         }
//     }
// }

// // Class representing the ATM machine
// class ATM {
//     private BankAccount account;
//     private Scanner scanner;

//     public ATM(BankAccount account) {
//         this.account = account;
//         scanner = new Scanner(System.in);
//     }

//     public void start() {
//         int choice;
//         do {
//             System.out.println("\n--- ATM MENU ---");
//             System.out.println("1. Check Balance");
//             System.out.println("2. Deposit");
//             System.out.println("3. Withdraw");
//             System.out.println("4. Exit");
//             System.out.print("Enter your choice: ");
//             choice = scanner.nextInt();

//             switch (choice) {
//                 case 1:
//                     checkBalance();
//                     break;
//                 case 2:
//                     deposit();
//                     break;
//                 case 3:
//                     withdraw();
//                     break;
//                 case 4:
//                     System.out.println("Thank you for using the ATM!");
//                     break;
//                 default:
//                     System.out.println("Invalid choice. Try again.");
//             }
//         } while (choice != 4);
//     }

//     private void checkBalance() {
//         System.out.println("Current Balance: ₹" + account.getBalance());
//     }

//     private void deposit() {
//         System.out.print("Enter amount to deposit: ₹");
//         double amount = scanner.nextDouble();
//         account.deposit(amount);
//         System.out.println("Amount deposited successfully.");
//     }

//     private void withdraw() {
//         System.out.print("Enter amount to withdraw: ₹");
//         double amount = scanner.nextDouble();
//         if (account.withdraw(amount)) {
//             System.out.println("Withdrawal successful.");
//         } else {
//             System.out.println("Insufficient balance or invalid amount.");
//         }
//     }
// }

// // Main class to run the program
// public class ATMInterface {
//     public static void main(String[] args) {
//         BankAccount userAccount = new BankAccount(1000.0); // Initial balance
//         ATM atm = new ATM(userAccount);
//         atm.start();
//     }
// }



