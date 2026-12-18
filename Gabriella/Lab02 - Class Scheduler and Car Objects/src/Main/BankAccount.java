/*
 * BankAccount - Building Java Programs chapter 8 lab: a name, a balance and a transaction fee,
 * with deposit() and withdraw(). A withdrawal only happens if the balance covers the amount plus the fee.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main.BankAccount
 */
// Each BankAccount object represents one user's account
// information including name and balance of money.

package Main;

public class BankAccount {
	String name;
	double balance;
	double transactionFee = 0.00;               // charged on every withdrawal

	public static void main(String[] args) {
		BankAccount account = new BankAccount();
		account.name = "Benson";
		account.deposit(17.25);
		account.transactionFee = 1.00;
		account.withdraw(5.00);                 // 17.25 - 5.00 - 1.00 = 11.25
		account.withdraw(50.00);                // refused: not enough money
		System.out.println(account.name + ": $" + account.balance);   // Benson: $11.25
	}

	public void deposit(double amount) {
		balance = balance + amount;
	}

	// Takes the money out only if the balance covers the amount plus the transaction fee.
	public void withdraw(double amount) {
		if (balance - amount - transactionFee >= 0) {          // enough money?
			balance = balance - amount - transactionFee;
		}
	}
}
