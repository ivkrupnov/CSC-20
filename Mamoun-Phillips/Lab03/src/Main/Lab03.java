package Main;

interface AccountActions {
	double deposit(int amount);
	double withdraw(int amount);
	
}

interface AccountInfo {

	default String welcomeMessage() {
		
		return "Welcome to the Bank.";
	}
	
	default String goodbyeMessage() {
		
		return "Thank you for using the Bank.";
	}
	
}

interface BankUtility {

	static double calculateInterest(double principal, double rate, int time) {
		
		if (principal < 0 || rate < 0 || time < 0) {
			return 0;
		} 
		
		double interest = principal * rate * time;
		return interest;
	}
	
}

public class Lab03 implements AccountActions, AccountInfo, BankUtility {
	public static void main(String[] args) {
		Lab03 bank = new Lab03();
		pr(bank.welcomeMessage());

		pr("Your new balance after deposit is: $" + bank.deposit(1000));
		Lab03.checkWithdrawalStatus(bank.withdraw(500));
    	pr("Your new balance after deposit is: $" + bank.deposit(2000));
		Lab03.checkWithdrawalStatus(bank.withdraw(3000));
		pr("Calculated interest is: $" + BankUtility.calculateInterest(1000, 0.05, 3));

		pr(bank.goodbyeMessage());

	}
	
	private double balance = 0;
	
	public static void checkWithdrawalStatus(double withdraw ) {
		
		if (withdraw >= 0) {
			pr("Your new balance after withdrawal is: $" + withdraw);
		} else {
			pr("You have insufficient funds for withdrawal.");
		}
	}
	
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
		
		if(balance - amount < 0) {
			return -1;
		}
		
		balance = balance - amount;
		return balance;
	}
}

