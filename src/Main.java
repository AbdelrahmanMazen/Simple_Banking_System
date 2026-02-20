import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //calling Scanner & Account class
        Scanner input = new Scanner(System.in);
        Account account = new Account();
        int choice = 0;

        //declaring Menu options
        String options_1 = """
                    What Do You Want To Do Sir?
                    1- View Balance
                    2- Deposit
                    3- Withdraw
                    """;

        //initializing balance

        //app starting
        System.out.print("UserName: ");
        String username = input.next();
        account.details(username);
        System.out.printf("Hello %s!\n", account.name);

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

            double enteredAmount;
            //choices logic
            if (choice == 1){
                account.currentBalance();
            }

            if (choice == 2) {
                System.out.print("Enter the amount to deposit: ");
                enteredAmount = input.nextDouble();
               account.deposit(enteredAmount);
                System.out.printf("You successfully deposited %.2f EGP\n", account.balance);
            }
            if (choice == 3) {
                System.out.print("Enter the amount to withdraw: ");
                enteredAmount = input.nextDouble();
                account.withdraw(enteredAmount);
                System.out.printf("You successfully withdraw %.2f EGP\n", enteredAmount);
            }
        }
        //Closing Scanner
        input.close();
    }
}
