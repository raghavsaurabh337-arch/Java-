/* Q3. Create an abstract class Bank with abstract method getInterestRate(). Create child classes SBI and HDFC and return different interest rates.*/

abstract class Bank{
	abstract float getInterestRate(int amount);
}
class SBI extends Bank{
	
float  getInterestRate(int amount)
{
	//int amount=10000;
	float interest=amount*4/100;
	return interest;
}
}

class HDFC extends Bank{
float getInterestRate(int amount)
{
	//int amount=10000;
	float interest=amount*7/100;
	return interest;
}
}

class BankInterest{
	
public static void main(String[] args){
	HDFC obj=new HDFC();
	System.out.println(obj.getInterestRate(20000));
	SBI obj1=new SBI();
	System.out.println(obj1.getInterestRate(30000));
	
}
}
