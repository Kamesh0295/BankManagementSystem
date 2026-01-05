import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AccountService service = new AccountService();

        while (true) {
            System.out.println("\n1.Create Account");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Check Balance");
            System.out.println("5.Mini Statement");
            System.out.println("6.Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Opening Balance: ");
                    double bal = sc.nextDouble();

                    service.createAccount(accNo, name, bal);
                    break;

                case 2:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double dep = sc.nextDouble();

                    service.deposit(accNo, dep);
                    break;

                case 3:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();

                    System.out.print("Enter Withdraw Amount: ");
                    double wd = sc.nextDouble();

                    service.withdraw(accNo, wd);
                    break;

                case 4:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();

                    service.checkBalance(accNo);
                    break;

                case 5:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();

                    service.miniStatement(accNo);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
