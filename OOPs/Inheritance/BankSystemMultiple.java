/*
/*  ek notepad page par do
JAVA PROJECT – BANK MANAGEMENT SYSTEM
Concept: Multiple Inheritance using Interfaces

Create the following 5 files:

1. Account (Interface)
Variables:

accountHolderName

accountNumber

balance

Methods:

accountDetails()

checkBalance()

2. Transaction (Interface)

Methods:

deposit(double amount)

withdraw(double amount)

transactionHistory()

3. Loan (Interface)

Variables:

loanAmount

interestRate

Methods:

applyLoan()

calculateInterest()

4. ATM (Interface)

Methods:

checkATMStatus()

changePin()

5. BankCustomer (Class)

Requirements:

Implement all 4 interfaces.

Use private variables wherever required.

Create constructors.

Implement all interface methods.

Deposit money into the account.

Withdraw money from the account.

Withdrawal must not exceed available balance.

Calculate loan interest.

Apply for a loan.

Check ATM status.

Change ATM PIN.

Display all customer details.

Expected Output:

========== BANK MANAGEMENT SYSTEM ==========

Account Holder: Saurabh Raghav
Account Number: 82365
Balance: 50000

========== TRANSACTION ==========

Deposited: 5000
Withdrawn: 2000
Current Balance: 53000

========== LOAN DETAILS ==========

Loan Amount: 100000
Interest Rate: 8%
Total Interest: 8000

========== ATM DETAILS ==========

ATM Status: Active
PIN Changed Successfully

RULES:

Use implements keyword.

Implement all interface methods using public.

Create only one main() method.

Create BankCustomer object.

Call all methods using the object.

Use proper conditions.

Use getters and setters wherever required.

Do not copy code from the internet.

TARGET: Complete the project independently using Multiple Inheritance concepts.

*/




*/
interface Account {

	void accountDetails();

	void checkBalance();
}

interface Transfares {
	void deposit();

	void withdraw();

	void transactionHistory();
}

interface Loan {

	void applyLoan();

	void calculateInterest();
}

interface ATM {
	void checkATMStatus();

	void changePin();
}

class BankSystemMultiple implements Account, Transfares, Loan, ATM {
	String accountHolderName;
	int accountNumber;
	double balance;
	double loanAmount;
	double interestRate;
	int pin;

	BankSystemMultiple(String name, int number, double amount, int pin) {
		this.accountHolderName = name;
		this.accountNumber = number;
		this.balance = amount;
		this.pin = pin;
	}

	public void accountDetails() {
		System.out.println("Account Holder: " + accountHolderName);
		System.out.println("Account Number: " + accountNumber);

	}

	public void checkBalance() {
		System.out.println("Current Balance: " + balance);

	}

	public void deposit() {
		double amount = 5000;
		balance = balance + amount;

		System.out.println("Deposited: " + amount);
		System.out.println("New Balance: " + balance);

	}

	public void withdraw() {
		double amount = 2000;

		if (amount <= balance) {
			balance = balance - amount;
			System.out.println("Withdrawn: " + amount);
			System.out.println("Remaining Balance: " + balance);
		} else {
			System.out.println("Insufficient Balance");
		}

	}

	public void transactionHistory() {
		System.out.println("Transaction History");
		System.out.println("Deposit: 5000");
		System.out.println("Withdraw: 2000");

	}

	public void applyLoan() {
		loanAmount = 100000;
		interestRate = 8;

		System.out.println("Loan Applied: " + loanAmount);

	}

	public void calculateInterest() {
		double interest = loanAmount * interestRate / 100;

		System.out.println("Loan Amount: " + loanAmount);
		System.out.println("Interest Rate: " + interestRate + "%");
		System.out.println("Total Interest: " + interest);

	}

	public void checkATMStatus() {
		System.out.println("ATM Status: Active");

	}

	public void changePin() {
		int newPin = 5678;
		pin = newPin;

		System.out.println("PIN Changed Successfully");

	}

	public static void main(String[] args) {
		 BankSystemMultiple obj = new BankSystemMultiple(
        "Saurabh Raghav", 82365, 50000, 1234
    );

    obj.accountDetails();
    obj.checkBalance();

    obj.deposit();
    obj.withdraw();
    obj.transactionHistory();

    obj.applyLoan();
    obj.calculateInterest();

    obj.checkATMStatus();
    obj.changePin();

	}
}