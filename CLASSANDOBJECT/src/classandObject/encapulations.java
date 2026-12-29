package classandObject;
class BankAccount1 {
	private double balance;
	public double getBalance(){
		return balance;
	}
	public void deposit(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("Amount Deposited");
			
		}else {
			System.out.println("Amount Deposiyed");
		}
	}
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance=balance-amount;
			System.out.println("Withdraw successful");
		}else {
			System.out.println("Insufficitent Balance");
		}
	}
}
public class encapulations {

	public static void main(String[] args) {
		BankAccount1 b=new BankAccount1();
		b.deposit(10000);
		
		b.withdraw(2000);
		System.out.println("Withdraw scccessful");

	}

}
