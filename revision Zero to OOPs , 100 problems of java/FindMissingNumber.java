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
			System.out.println(" values :  "+arr[i]);
		}
		
		boolean find=false;
		int p;
		for( p=0;p<=arr[size-1];p++){
		System.out.println("Array last values print; "+arr[p]);
			if(i==arr[p]){
				find=true;
			}
		}
			if(!find){
				System.out.println("MIssing values : "+find);
			}
		
		
	}
}