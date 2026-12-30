package Inheritance;
class BankAccount12 {

    int accountNumber;
    double balance;

    BankAccount12(int accountNumber, double balance) {

        this.accountNumber = accountNumber;
        this.balance = balance;
    }
}

class SavingsAccount12 extends BankAccount12 {

    double interestRate;

    SavingsAccount12(int accountNumber, double balance, double interestRate) {

        super(accountNumber, balance);

        this.interestRate = interestRate;
    }

    void displayDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}


public class Constructorinheritance1 {

	public static void main(String[] args) {
		SavingsAccount12 s = new SavingsAccount12(12345, 50000, 5.5);

        s.displayDetails();
		
	}

}
