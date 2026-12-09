/* 5. Create a Bank class with a static method bankDetails() and a non-static method accountDetails(). Call both methods.
*/
class Bank{
	static void bankDetails(){
		String bankName="SBI";
		String bankaddress="Satawra (B.S.R)";
		int bankcode=9912;
		System.out.println("BANK :"+bankName+" "+bankcode+" "+bankaddress);
		
	}
	void accountDetails(){
		int accountNumber=2323223;
		String name="Saurabh singh raghav";
		System.out.println("Account : "+accountNumber+" "+name);
		
	}
}
class BankMethodStaticNonStatic{
	public static void main(String [] args){
		Bank obj=new Bank();
		Bank.bankDetails();
		obj.accountDetails();
		
	}
}