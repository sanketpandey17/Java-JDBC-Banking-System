import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. View Customers");
            System.out.println("6. Transfer Money");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Balance: ");
                    double balance = sc.nextDouble();

                    System.out.print("Enter Passcode: ");
                    int passCode = sc.nextInt();

                    CustomerDAO.addCustomer(
                            name,
                            balance,
                            passCode);

                    break;

                case 2:

                    System.out.print("Enter Account No: ");
                    int acc1 = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amount1 = sc.nextDouble();

                    CustomerDAO.depositMoney(
                            acc1,
                            amount1);

                    break;

                case 3:

                    System.out.print("Enter Account No: ");
                    int acc2 = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amount2 = sc.nextDouble();

                    CustomerDAO.withdrawMoney(
                            acc2,
                            amount2);

                    break;

                case 4:

                    System.out.print("Enter Account No: ");
                    int acc3 = sc.nextInt();

                    CustomerDAO.checkBalance(acc3);

                    break;

                case 5:

                    CustomerDAO.viewCustomers();

                    break;

                case 6:

                    System.out.print("Enter Sender Account No: ");
                    int sender = sc.nextInt();

                    System.out.print("Enter Receiver Account No: ");
                    int receiver = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();

                    CustomerDAO.transferMoney(
                            sender,
                            receiver,
                            amount);

                    break;

                case 7:

                    sc.close();
                    System.out.println("Thank You!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}