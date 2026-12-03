/*
2. Bank Account
Create a BankAccount class with private variables accountHolder, accountNumber, and balance. Create getter and setter methods. Do not allow negative balance.
*/
import java.util.*;
class BankAccount{
private String accountHolder="saurabh";
private long accountNumber=87772;
private	int balance=100;


// getter methods
	String getaccountHolder(){
		return accountHolder;
	}
	double getaccountNumber(){
		return accountNumber;
	}
	int getbalance(){
		return balance;
	}
	
	// setter methods
	
	void setaccountHolder(String accountHolder){
		this.accountHolder=accountHolder;
	}
	void setbalance(int balance){
		if(balance>=0){
		
		this.balance+=balance;
		}
		else{
			System.out.println("Do not allow negative balance.");
		}
	}
	
	
	void display(){
		System.out.println("accountHolder name;  " +getaccountHolder());
		System.out.println("accountNumber ; " +getaccountNumber());
		System.out.println("accountHolder name; " +getbalance());
	}
}
class BankAccountNegativeBalance{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		BankAccount obj=new BankAccount();
		System.out.println("Enter the Amount:");
		int amount=sc.nextInt();
		obj.setbalance(amount);
		obj.display();
		
	} 
}