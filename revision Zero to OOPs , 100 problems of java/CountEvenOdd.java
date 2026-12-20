/*n  Count even and odd elements; sum and average
*/
import java.util.*;
class CountEvenOdd{
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter tha array size:");
	int size=sc.nextInt();

	System.out.println("Enter the array values ");
		int[] arr = new int[size];
	for(int i=0;i<size;i++){
			arr[i] = sc.nextInt();
	}
	
	
	
//logic  
	int oddcount=0;
	int evencount=0;
	int sumodd=0;
	int sumeven=0;
	for(int i=0;i<arr.length;i++){
		if(arr[i]%2==0){
			evencount++;
			sumeven+=arr[i];
			
		}s
		else{
			oddcount++;
			sumodd+=arr[i];
		}
	}
	System.out.println("Even number: " + evencount);
	System.out.println("Sum of even numbers: " + sumeven);

	System.out.println("Odd number: " + oddcount);
	System.out.println("Sum of odd numbers: " + sumodd);
	
}
}