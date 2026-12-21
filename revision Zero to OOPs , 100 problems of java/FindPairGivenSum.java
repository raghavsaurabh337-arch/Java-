/* . Two Sum: find a pair with a given sum	*/
import java.util.*;
class FindPairGivenSum{
	public static void main(String[] args){
	int [] arr={3,4,5,6,8,6};
		int target=7;
	int sum;
	for(int i=0;i<arr.length;i++){
	
		for(int j=i+1;j<arr.length;j++){
		 sum=arr[i]+arr[j];
		 if(sum==target){
			System.out.println("find "+target);
			return ;
		}
		
	
		}
		}
		
			System.out.println(" not find "+target);
		
	}
}