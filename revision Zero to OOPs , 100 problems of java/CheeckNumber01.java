/* 1. . Check whether a number is even or odd;positive, negative or zero*/
import java.util.*;

class CheeckNumber01{
public static void main(String[] arg){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number : ");
	int number=sc.nextInt();
	if(number%2==0 || number<0){
		System.out.println("Number positive and even: "+number);
		
	}
	else if(number%2==1||number<0){
		System.out.println("Number negative and odd: "+number);

	}
	else{
		System.out.println("Number zero : "+number);

		
	}
	
}
}