import java.util.Scanner;

public class Project2 {
    static double balance = 1000;

    // MENU FUNCTION //
    public static void menu() {
        Scanner input = new Scanner(System.in);
        int start;

        System.out.print("\n---------------------\n");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("---------------------");
        System.out.print("Choose option: ");
        start = input.nextInt();

        switch (start) {
            case 1:
                {
                balance();
                menu();
                break;
                }
            case 2:
                {
                deposit();
                menu();
                break;
                }
            case 3:
                {
                withdraw();
                menu();
                break;
                }
            case 4:
                {
                exit();
                break;
                }
            default:
                {
                System.out.print("INVALID CHOICE!");
                menu();
                break;
                }
        }
    }

    // BALANCE FUNCTION ( I )
    public static void balance() {
        System.out.println("\nYour current balance: RM" + balance + "\n\n");
    }

    // DEPOSIT FUNCTION ( II )
    public static void deposit() {
        Scanner input = new Scanner(System.in);
        double depositValue;

        System.out.print("\nEnter amount to deposit: ");
        depositValue = input.nextDouble();

        if (depositValue > 0) {
            balance += depositValue;

            System.out.println("\nDeposit successful!");
            System.out.println("New balance: RM" + balance + "\n\n");

        } else {
            System.out.println("\nInvalid amount!");
            System.out.println("Transaction cancelled.\n\n");
        }
    }

    // WITHDRAW FUNCTION ( III )
    public static void withdraw() {
        Scanner input = new Scanner(System.in);
        double withdrawValue;

        System.out.print("\nEnter amount to withdraw: ");
        withdrawValue = input.nextDouble();

        if (withdrawValue > balance) {
            System.out.println("\nInsufficient balance!");
            System.out.println("Transaction cancelled.\n");
        } else {
            balance -= withdrawValue;

            System.out.println("\nWithdraw successful!");
            System.out.println("Remaining balance: RM" + balance + "\n\n");
        }
    }

    // EXIT FUNCTION ( IIII )
    public static void exit() {
        System.out.println("\nThank you for using Mini ATM System.");
        System.out.println("Goodbye!");
    }


    // MAIN FUNCTION
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pin;

        System.out.println("======================");
        System.out.println("   MINI ATM SYSTEM");
        System.out.println("======================");

        System.out.print("\nEnter PIN: ");
        pin = input.nextInt();

        if (pin == 1234) {
            System.out.print("Access Granted!\n");
            menu();
        } else {
            System.out.print("Incorrect PIN.\n");
            System.out.println("Access Denied.");
            System.out.println("System terminated.");
        }
    }
}
