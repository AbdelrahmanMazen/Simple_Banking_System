public class Account {
    String name;
    double balance;
    void details(String name){
        this.name = name;
    }
    void currentBalance() {
        //printing given balance
        System.out.println("===================================");
        System.out.printf("Your current balance is: %.2f EGP\n",this.balance);
        System.out.println("===================================");
    }
    void deposit(double enteredAmount) {
        //performing operations
        this.balance += enteredAmount;
    }

    //Withdraw function
     void withdraw(double enteredAmount) {
        //performing operations
        double newAmount = this.balance - enteredAmount;
        //checking for loans
        if (newAmount < 0) {
            System.out.printf("You owe the bank %.2f EGP Please Pay in a due of 30 days!🥲\n", newAmount);
        }
        this.balance = newAmount;
    }

}

