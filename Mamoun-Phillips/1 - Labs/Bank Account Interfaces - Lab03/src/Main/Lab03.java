/*
 * Lab03 - Bank Account Interfaces
 * Three interfaces show the three kinds of interface methods: abstract (deposit/withdraw),
 * default (welcome/goodbye messages) and static (simple interest). Lab03 implements all three;
 * withdraw() returns -1 and leaves the balance alone when there is not enough money.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/1 - Labs/Bank Account Interfaces - Lab03"
 *   javac -d out src/Main/*.java
 *   java -cp out Main.Lab03
 */

package Main;

interface AccountActions {                                     // any class that implements this must write both methods
	double deposit(int amount);                                   // abstract: no body here
	double withdraw(int amount);

}

interface AccountInfo {                                   // interface with DEFAULT methods

	default String welcomeMessage() {                             // default: has a body; classes get it for free

		return "Welcome to the Bank.";
	}

	default String goodbyeMessage() {                             // may be overridden

		return "Thank you for using the Bank.";
	}

}

interface BankUtility {                                        // static: called as BankUtility.calculateInterest(...)

	// Simple interest = principal * rate * time. Returns 0 for any negative input.
	static double calculateInterest(double principal, double rate, int time) {

		if (principal < 0 || rate < 0 || time < 0) {                 // invalid input -> 0
			return 0;
		}

		double interest = principal * rate * time;                   // I = P * r * t
		return interest;
	}

}

// Lab03 IS-A AccountActions, AccountInfo and BankUtility (implements all three).
public class Lab03 implements AccountActions, AccountInfo, BankUtility {
	public static void main(String[] args) {
		Lab03 bank = new Lab03();                                    // balance starts at 0
		pr(bank.welcomeMessage());                                   // default method from AccountInfo

		pr("Your new balance after deposit is: $" + bank.deposit(1000));
		Lab03.checkWithdrawalStatus(bank.withdraw(500));             // 500.0
    	pr("Your new balance after deposit is: $" + bank.deposit(2000));
		Lab03.checkWithdrawalStatus(bank.withdraw(3000));            // -1: not enough money
		pr("Calculated interest is: $" + BankUtility.calculateInterest(1000, 0.05, 3));  // static interface method -> 150.0

		pr(bank.goodbyeMessage());

	}

	private double balance = 0;                                   // each account object has its own balance

	// Prints the new balance, or an error if withdraw() returned -1.
	public static void checkWithdrawalStatus(double withdraw ) {

		if (withdraw >= 0) {                                         // a real balance came back
			pr("Your new balance after withdrawal is: $" + withdraw);
		} else {
			pr("You have insufficient funds for withdrawal.");
		}
	}

	// Generic print helper: works for any type E.
	public static <E> void pr(E item) {
		System.out.println(item);
	}

	@Override
	public double deposit(int amount) {
		balance = balance + amount;
		return balance;
	}

	@Override
	public double withdraw(int amount) {

		if(balance - amount < 0) {                                   // would go below 0
			return -1;                                                  // refuse; balance unchanged
		}

		balance = balance - amount;
		return balance;
	}
}
