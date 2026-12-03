/* 4. ATM Withdrawal
Create an ATM class with a private variable balance. Create deposit(), withdraw(), and getBalance() methods. Do not allow withdrawal if the balance is insufficient.
*/ 
import java.util.*;
class Atm{
	private long balance=234;
	void deposit(int amount){
		if(amount>0){
			balance+=amount;
			System.out.println("deposit successful");
		}
		
	}
	void withdraw(int amount){
		if(amount>0 && amount<=balance){
			balance-=amount;
			System.out.println("Withdrawal successful");
		}
		else{
			System.out.println("you are account balance "+getBalance());
		}
		
	}
	long getBalance(){
		
		return balance;
	}
	
}

class AtmSystem{
	public static void main(String [] args){
		Scanner sc =new Scanner(System.in);
		Atm obj=new Atm();
		System.out.println("1. Deposit balance");
		System.out.println("2. withdrawal balance");
		System.out.println("3.Check balance");
		System.out.println("4. Exit");
		int choice=sc.nextInt();
		switch(choice){
			case 1:
				System.out.println("Enter the deposit amount:");
				int depositAmount=sc.nextInt();
				obj.deposit(depositAmount);
				System.out.println("you are now Account balance "+ obj.getBalance());
				break;
			case 2:
			System.out.println("Enter the withdrawal amount:");
				int withdrawAmount=sc.nextInt();
				obj.withdraw(withdrawAmount);
				System.out.println("you are now Account balance..... "+ obj.getBalance());
				break;
			case 3:
				System.out.println("you are now Account balance "+ obj.getBalance());
					break;
			 default:
					System.out.println("Exit the Account");
				
		}
		
		
	}
}