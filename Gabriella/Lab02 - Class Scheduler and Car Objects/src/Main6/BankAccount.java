/*
 * BankAccount - Building Java Programs chapter 8: an account with a name and a balance, deposit(),
 * withdraw() (only if the balance covers the amount plus the fee) and toString().
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main6.BankAccount
 */
package Main6;

//Each BankAccount object represents one user's account
//information including name and balance of money.

public class BankAccount {
	
	public static void main(String[] args) {
		
		BankAccount benben = new BankAccount("Benson", 17.25);   // constructor sets name and balance
		benben.withdraw(5.00);                                     // 17.25 -> 12.25
		benben.withdraw(100.00);                                   // refused: not enough money
		System.out.println(benben);                                // calls toString(): "Benson, $12.25"
	}
	
	String name;
	double balance;
	double transactionFee = 0.00;               // charged on every withdrawal
	

	public BankAccount(String name, double bal) {
		this.balance = bal;
		this.name = name;
	}

	public void deposit(double amount) {
		balance = balance + amount;
	}

	// Takes the money out only if the balance covers the amount plus the fee.
	// (Before, the amount came out first, so the balance could go below zero.)
	public void withdraw(double amount) {
		if (balance - amount - transactionFee >= 0) {          // enough money?
			balance = balance - amount - transactionFee;
		}
	}
	
	// Used when the account is printed.
	public String toString() {
		return name + ", $" + balance;
	}
}