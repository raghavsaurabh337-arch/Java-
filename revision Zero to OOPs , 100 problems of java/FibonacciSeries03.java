/* Fibonacci series up to N terms (loop and
recursion)*/
import java.util.*;
class FibonacciSeries03{
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the values:");
	int number=sc.nextInt();
	int first=0;
	int second=1;    
	int next;
	
	for(int i=0;i<number;i++){
		System.out.print(first + " ");
		next=first+second;
		first=second;
		second=next;
		
		
		
	}
	
}
}