
/*Q2. Bank Account (Easy)
Create a BankAccount class with private variable balance. Create deposit, withdraw and getBalance methods.
*/
class Bank{
	private int  balance=100;
	void deposit(int balance){
		if(balance>0){
			this.balance+=balance;
			System.out.println("Successful  deposit ");

		}
		else{
			System.out.println("enter the postive values:");
		}
		
		
	}
	void withdraw(int balance){
		if(this.balance>=balance){
			this.balance-=balance;
			System.out.println("Successful withdrawal");

		}
		else{
		System.out.println("can not corrtenly amount "  +this.balance);

		}
		
	}	
	int  getBalance(){
		
		return this.balance;
	}
	void display(){
		System.out.println(balance);
	}
}
class BankAccount extends Bank	{
	
	public static void main(String[] args){
		BankAccount obj=new BankAccount();
		obj.deposit(2323);
		obj.withdraw(2000);
		obj.display();
	}
}

