import java.util.Scanner;

public class Main {

    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        double balance =0;
        boolean isRunning = true;
        int choice;

        while(isRunning) {

            System.out.println("***************");
            System.out.println("BANKING PROGRAM");
            System.out.println("***************");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("***************");

            System.out.print("Enter your choice (1-4): ");
            choice = scan.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit( );
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");
            }
        }

        System.out.println("*************************");
        System.out.println("Thank you! have nice day!");
        System.out.println("*************************");

        scan.close();

    }

    public static void  showBalance(double balance) {

        System.out.println("***************");
        System.out.printf("$%f\n",balance);

    }

    public static double  deposit() {

        double amount;

        System.out.print("Enter an amount to be deposit");
        amount = scan.nextDouble();

        if (amount < 0) {
            System.out.println("amount can't be negative");
            return 0;
        }
        else{
            return amount ;
        }



    }

    public static double  withdraw(double balance) {

        double amount;

        System.out.println("Enter an amount to be withdraw");
        amount = scan.nextDouble();

        if(amount > balance) {
        System.out.println("INSUFFICIENT FUNDS");
        return 0;
        }
        else if(amount < 0){
            System.out.println("Amount can't be negative");
            return 0;
        }
        else{
            return amount ;
        }
    }
}