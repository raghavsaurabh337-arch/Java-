/*

Q5. Bank Interest
Create Bank parent class and SBI, HDFC child classes.
- Create same method getInterestRate().
- Display different interest rates using method overriding.

*/

class Bank{
	int amount;
	Bank(int amount){
		this.amount=amount;
		
	}
	int getInterestRate(int amount){
		return amount;
	}

}
class SBI extends Bank{
	SBI(int amount){
		super(amount);
		double interest=3*amount/100;
	}
}
class HDFC extends SBI{
		HDFC(int amount){
		super(amount);
		double interes=5*amount/100;
	}
}
class BankInterest extends SBI, HDFC{
	void display(){
		System.out.println("SBI"+interest);
		System.out.println("SBI"+interes);
		
	}
	public static void main(String[] args){
		BankInterest obj=new BankInterest(2212);
		obj.display();
		
	}
}