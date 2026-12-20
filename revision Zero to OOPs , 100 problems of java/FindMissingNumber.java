/*  Find the missing number from 1 to N	*/
import java.util.*;
class FindMissingNumber{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the Array size");
		int size=sc.nextInt();
		System.out.println("Enter the number of values");
		// user input 
		int []arr=new int[size];
		for(int i=0;i<size;i++){
			arr[i]=sc.nextInt();
			
			
		}
		
		// user values print 
		int i;
		for(i=0;i<size;i++){		
			
		}
		System.out.println(" values :  "+arr[size-1]);
		for(int p=0;p<arr[arr.length-1];p++){
			System.out.print("find values; "+arr[p]);
		}
		
		
		
	}
}