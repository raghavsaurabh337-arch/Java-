/* Check whether a number is a palindrome*/
import java.util.*;   
class CheckWhetherPalindrome05{
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number:");
	int number=sc.nextInt();
	 String str = String.valueOf(number);
	 	String str=String.valueOf(number);
	int start=0;
	int last=str.length()-1;
	for(int i=0;i<str.length()/2;i++){
		
		if(str.charAt(start)!=str.charAt(last)){
			System.out.println("not palindrome");
			return;
		}
		start++;
		last--;
		
	}
	
	
	System.out.println("palindrome");
	    
}
}