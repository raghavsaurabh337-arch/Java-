/* Q6. Create an abstract class Payment with abstract method makePayment(). Create child classes UPI, CreditCard and NetBanking and implement different payment methods.
*/

abstract class Payment{
	abstract void makePayment(int amount);
}
class UPI extends Payment{
	 void makePayment(int amount){
		System.out.println("Successful Payment with UPI "+amount); 
	 }
}
class CreditCard extends Payment{
	 void makePayment(int amount){
		 System.out.println("Successful Payment with CreateCard "+amount);
		
	}
}
class NetBanking extends Payment{
	 void makePayment(int amount){
		 System.out.println("Successful Payment with NetBanking "+amount);
		
	}
}
class PaymentSystem	 {
public static void main(String[] args){
	UPI o=new UPI();
	o.makePayment(2999);
	
	CreditCard ob=new CreditCard();
	ob.makePayment(5000);
	
	NetBanking obj=new NetBanking();
	obj.makePayment(900);
	
	
}
}