import java.util.Scanner;
public class Main {
    //Deposit function
    public static double deposit(double balance, double enteredAmount) {
        //performing operations
        return balance + enteredAmount;
    }

    //Withdraw function
    public static double withdraw(double balance, double enteredAmount) {
        //performing operations
        double newAmount = balance - enteredAmount;
        //checking for loans
        if (newAmount < 0) {
            System.out.printf("The Bank Owes You %.2f EGP Please Pay in a due of 30 days!🥲\n", newAmount);
        }
        return newAmount;
    }

    //View balance function
    public static void currentBalance(double balance) {
        //printing given balance
        System.out.println("===================================");
        System.out.printf("Your current balance is: %.2f EGP\n",balance);
        System.out.println("===================================");
    }

    //Main function
    public static void main(String[] args) {
        //calling scanner
        Scanner input = new Scanner(System.in);
        int choice = 0;

        //declaring Menu options
        String options_1 = """
                    What Do You Want To Do Sir?
                    1- View Balance
                    2- Deposit
                    3- Withdraw
                    """;

        //initializing balance
        double balance = 0;

        //app starting
        System.out.print("UserName: ");
        String username = input.next();
        System.out.printf("Hello %s!\n", username);

        //while loop to keep the app running
        while (choice != 5) {
            //taking info from user
            System.out.println(options_1);
            System.out.println("Enter Your Choice [5 to exit]: ");
            choice = input.nextInt();

            //looping attempts if choise is wrong
            for (int i = 4; i >= 1; i--) {

                if (choice < 1 || choice > 5) {
                    System.out.println("Sir, Please Choose From The Provided Numbers!");
                    System.out.printf("You Got %d Attempts\n", i);
                    System.out.print("Your Choice is: ");
                    choice = input.nextInt();
                }

            }

            //choices logic
            if (choice == 1){
                currentBalance(balance);
            }

            if (choice == 2) {
                System.out.print("Enter the amount to deposit: ");
                double enteredAmount = input.nextDouble();
                balance = deposit(balance, enteredAmount);
                System.out.printf("You successfully deposited %.2f EGP\n", enteredAmount);
            }
            if (choice == 3) {
                System.out.print("Enter the amount to withdraw: ");
                double enteredAmount = input.nextDouble();
                balance = withdraw(balance, enteredAmount);
                System.out.printf("You successfully withdraw %.2f EGP\n", enteredAmount);
            }
        }
        //Closing Scanner
        input.close();
    }
}
