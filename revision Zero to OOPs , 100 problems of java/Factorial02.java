/*  Factorial of a number (using a loop and
recursion)*/

import java.util.*;
class Factorial02{
	int fact(int number){
		if(number==0 || number==1){
			return 1;
		}
		else{
			int result=1;
			for(int i=number;i>1;i--){
				result=result*i;
				
			}
			return result;
		}
		
	}
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the a number");
		int number=sc.nextInt();
		Factorial02 obj=new Factorial02();
		System.out.println(obj.fact(number));
	}

}