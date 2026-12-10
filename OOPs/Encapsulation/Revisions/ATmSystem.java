
/*Q5. ATM System (Hard)
Create an ATM class with private variables accountNumber, pin and balance. Create methods for PIN checking, deposit, withdrawal and balance checking. 
Allow withdrawal only when the PIN is correct and balance is sufficient.
*/
import java.util.*;

class ATM {
	private String accountNumber = "1381000100132963";
	private int pin = 6295;
	private int balance = 89;
	Scanner sc = new Scanner(System.in);

	int getbalance() {
		return balance;
	}

	   void pin() {
		   
        System.out.println("Enter your account number:");
        String accountNumber = sc.next();

        if (this.accountNumber.equals(accountNumber)) {

            System.out.println("Enter new ATM PIN:");
            int pin = sc.nextInt();

            if (pin >= 1000 && pin <= 9999) {
                this.pin = pin;
                System.out.println("ATM PIN successfully created");
            } else {
                System.out.println("PIN must be 4 digits");
            }

        } else {
            System.out.println("Account number does not match");
        }
    }

	void deposit() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the deposit amount:");
		int amount = sc.nextInt();

		if (balance >= 0) {
			System.out.println("Enter your the pin:");
			int pin = sc.nextInt();
			if (this.pin == pin) {
				this.balance += amount;
				System.out.println("You account balance " + getbalance());
			} else {
				System.out.println("don't corrcet pin");
				return;
			}
		} else {
			System.out.println("your enter amount negative values");
		}

	}

	void withdrawal() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the deposit amount:");
		int amount = sc.nextInt();
		if (this.balance >= amount && amount > 0) {
			System.out.println("Enter tha ATM PIN");
			int pin = sc.nextInt();
			System.out.println("Enter tha accountNumber ");
			int accountNumber = sc.nextInt();
			if (this.pin == pin && this.accountNumber.equals(accountNumber)) {
				this.balance -= balance;
				System.out.println("successful withdrawal " + getbalance());

			} else {
				System.out.println("do not match the pin and accountNumber");
				return;
			}

		} else {
			System.out.println("do not negative values and you are low balance" + getbalance());

		}

	}

	void balance() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the pin");
		int pin = sc.nextInt();
		if (this.pin == pin) {
			System.out.println("YOU BALANCE " + getbalance());
		} else {
			System.out.println("don't corrcet pin");
		}

	}

}

class ATmSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ATM obj = new ATM();
		int choice;
		do{
		System.out.println("\n===== ATM MENU =====");
			
		System.out.println("1.Deposit");
		System.out.println("2.withdrawal");
		System.out.println("3.NEW ATM PIN Create");
		System.out.println("4.Balance checking...");
		System.out.println("5.Exit...");
		
		
		
		System.out.print("Enter the choice number:");
		
		choice = sc.nextInt();
		switch (choice) {

			case 1:

				obj.deposit();
				break;

			case 2:

				obj.withdrawal();
				break;
			case 3:
				obj.pin();
				break;
			case 4:

				obj.balance();
				break;
			case 5:
				System.out.println("EXIT The account ");
				break;
			default:
				System.out.println("Invalid number ");
		}
		}while(choice!=5);

	}
}
