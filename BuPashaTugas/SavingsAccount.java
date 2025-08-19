package BuPashaTugas;

public class SavingsAccount {
    public double balance;
    public double interestRate;
    public String name;

    public void displayCustomer() {
        System.out.println("Customer: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Interest Earned: " + (balance * interestRate));
        System.out.println("-------------------------------");
        System.out.println("Total Balance after Interest: " + balance + (balance * interestRate));
        System.out.println("-------------------------------");
        System.out.println("Thank you for banking with us!");
    }// end method displayCustomer
}// end class SavingsAccount