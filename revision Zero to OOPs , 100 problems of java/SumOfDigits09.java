
/* 9. Sum of digits, count of digits and reverse of a number */
import java.util.*;

class SumOfDigits09 {
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the values : ");
		int number=sc.nextInt();
		int sum=0;
		for(int i=0;i<=number;i++){
			sum+=i;
			
			
		}
		System.out.println("Sum of digits: "+sum);
		
		
		
		// count
			
		String str=String.valueOf(number);
		int count=0;
		count=str.length();
		System.out.println("count of number"+count);
		System.out.println(str);
		
			
	
	}
	

}