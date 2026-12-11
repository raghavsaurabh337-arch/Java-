/* Q5. Banking System Hard
Create three interfaces Deposit, Withdraw and CheckBalance.

Requirements:

Initial balance = ₹10,000.

Deposit money into account.

Withdraw money from account.

Check current balance.

Prevent withdrawal if balance is insufficient.

Create a class BankAccount implementing all three interfaces.
*/
interface Deposit{
	void deposit(int amount);
	
}
interface Withdraw{
	void withdraw(int amount);
}
interface CheckBalance{
	void checkBalance();
	
}

class BankingSystem implements Deposit, Withdraw, CheckBalance {
	int balance=10000;
	public void deposit(int amount){
		this.balance+=amount;
		
	}
	public void withdraw(int amount){
		this.balance-=amount;
		
	}
	public void checkBalance(){
		System.out.println(this.balance);
		
	}
	
	public static void main(String[] args){
		BankingSystem obj=new BankingSystem();
		obj.deposit(2000);
		obj.checkBalance();
		obj.withdraw(5000);
		obj.checkBalance();
		
	}
}