/*
 * ============================================================================
 *  Lab03.java  (package Main)  -  Bank Account with three INTERFACES
 * ============================================================================
 *  WHAT IT DOES
 *    Shows the three kinds of interface methods (abstraction):
 *      AccountActions : ABSTRACT methods (deposit, withdraw) - no body, the
 *                       class MUST implement them (@Override).
 *      AccountInfo    : DEFAULT methods - have a body, the class inherits them
 *                       for free (welcomeMessage, goodbyeMessage).
 *      BankUtility    : STATIC method - called on the interface name itself:
 *                       BankUtility.calculateInterest(...)
 *    Lab03 implements all three and runs a small deposit/withdraw scenario.
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick "Lab03 - Bank Account Interfaces".
 *    2. Open src/Main/Lab03.java and click "Run" above main().
 *
 *  HOW TO RUN IN A TERMINAL (package Main -> run from src/)
 *    cd "Lab03 - Bank Account Interfaces/src"
 *    javac Main/Lab03.java
 *    java Main.Lab03
 *
 *  EXPECTED OUTPUT
 *    Welcome to the Bank.
 *    Your new balance after deposit is: $1000.0        (0 + 1000)
 *    Your new balance after withdrawal is: $500.0      (1000 - 500)
 *    Your new balance after deposit is: $2500.0        (500 + 2000)
 *    You have insufficient funds for withdrawal.       (2500 - 3000 < 0 -> -1)
 *    Calculated interest is: $150.0                    (1000 * 0.05 * 3)
 *    Thank you for using the Bank.
 *
 *  KEY IDEAS : a class can implement MANY interfaces (Java has no multiple
 *              class inheritance). -1 is used as a "failed" signal value.
 *  BIG-O     : every method is O(1).
 * ============================================================================
 */
package Main;                                             // file lives in src/Main

interface AccountActions {                                // contract: any account must do these
	double deposit(int amount);                           // abstract (implicitly public abstract)
	double withdraw(int amount);                          // abstract

}

interface AccountInfo {                                   // interface with DEFAULT methods

	default String welcomeMessage() {                     // default = has a body, inherited as-is

		return "Welcome to the Bank.";
	}

	default String goodbyeMessage() {                     // implementing classes MAY override it

		return "Thank you for using the Bank.";
	}

}

interface BankUtility {                                   // interface with a STATIC helper

	// Simple interest = principal * rate * time. Returns 0 for any negative input.
	static double calculateInterest(double principal, double rate, int time) {

		if (principal < 0 || rate < 0 || time < 0) {      // EDGE CASE: invalid inputs
			return 0;
		}

		double interest = principal * rate * time;        // I = P * r * t
		return interest;
	}

}

// Lab03 IS-A AccountActions, AccountInfo and BankUtility (implements all three).
public class Lab03 implements AccountActions, AccountInfo, BankUtility {
	public static void main(String[] args) {              // entry point
		Lab03 bank = new Lab03();                         // create the account object (balance = 0)
		pr(bank.welcomeMessage());                        // inherited DEFAULT method

		pr("Your new balance after deposit is: $" + bank.deposit(1000));   // 1000.0
		Lab03.checkWithdrawalStatus(bank.withdraw(500));                   // 500.0
    	pr("Your new balance after deposit is: $" + bank.deposit(2000));   // 2500.0
		Lab03.checkWithdrawalStatus(bank.withdraw(3000));                  // -1 -> insufficient funds
		pr("Calculated interest is: $" + BankUtility.calculateInterest(1000, 0.05, 3)); // static interface call -> 150.0

		pr(bank.goodbyeMessage());                        // inherited DEFAULT method

	}

	private double balance = 0;                           // instance field: each account has its own balance

	// Prints the new balance, or an error if withdraw() returned -1.
	public static void checkWithdrawalStatus(double withdraw ) {

		if (withdraw >= 0) {                              // a real balance came back
			pr("Your new balance after withdrawal is: $" + withdraw);
		} else {                                          // -1 means the withdrawal was refused
			pr("You have insufficient funds for withdrawal.");
		}
	}

	// Generic print helper: works for any type E.
	public static <E> void pr(E item) {
		System.out.println(item);
	}

	@Override                                             // implements AccountActions.deposit
	public double deposit(int amount) {
		balance = balance + amount;                       // add to the balance
		return balance;                                   // return the new balance
	}

	@Override                                             // implements AccountActions.withdraw
	public double withdraw(int amount) {

		if(balance - amount < 0) {                        // EDGE CASE: would go negative
			return -1;                                    // refuse, balance unchanged
		}

		balance = balance - amount;                       // subtract
		return balance;                                   // new balance
	}
}
