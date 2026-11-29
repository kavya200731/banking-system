
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankAccountDAO dao = new BankAccountDAO();

        int choice;

        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Search Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.println("1. Savings Account");
                    System.out.println("2. Current Account");
                    System.out.print("Select Account Type: ");
                    int type = sc.nextInt();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    BankAccount account;

                    if (type == 1) {
                        account = new SavingsAccount(id, name, balance);
                        dao.insertAccount(account, "Savings");
                    } else if (type == 2) {
                        account = new CurrentAccount(id, name, balance);
                        dao.insertAccount(account, "Current");
                    } else {
                        System.out.println("Invalid account type!");
                        break;
                    }
                    break;

                case 2:
                    System.out.print("Enter Account ID: ");
                    int searchId = sc.nextInt();

                    BankAccount acc = dao.searchAccount(searchId);
                    dao.displayAccount(acc);
                    break;

                case 3:
                    System.out.print("Enter Account ID: ");
                    int depositId = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();

                    dao.deposit(depositId, depositAmount);
                    dao.displayAccount(dao.searchAccount(depositId));
                    break;

                case 4:
                    System.out.print("Enter Account ID: ");
                    int withdrawId = sc.nextInt();

                    System.out.print("Enter Withdrawal Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    dao.withdraw(withdrawId, withdrawAmount);
                    dao.displayAccount(dao.searchAccount(withdrawId));
                    break;

                case 5:
                    System.out.println("Thank you for using Banking System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
