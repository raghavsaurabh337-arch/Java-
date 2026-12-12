/*  Check for a prime number; print all primes in a range*/
class PrimeNumber04{
public static void main(String[] args){
	int number=6;
	int count=0;
	for(int i=1;i<=number;i++){
		if(number%i==0){
			count++;
		}
		
	}
	
	
	if(count==2 ){
		System.out.println("number is  prime ");
	}
	else{
	System.out.println("number is not  prime ");
	}
}
}