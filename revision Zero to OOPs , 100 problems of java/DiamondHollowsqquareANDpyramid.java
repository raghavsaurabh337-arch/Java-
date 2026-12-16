/* Diamond; hollow square and hollow pyramid */
import java.util.*;
class Diamond{
	void diamond(int number){
	
		for(int i=1;i<=number;i++){
			  for(int j=number;j>=i;j--){
				  System.out.print(" ");
			  }
			  for(int p=1;p<=i;p++){
				  System.out.print(" *");
			  }
			  
			  System.out.println(" ");
		}
		for(int i=1;i<=number;i++){
			for(int j=1;j<=i;j++){
				System.out.print(" ");
			}
			for(int p=number;p>=i;p--){
				System.out.print(" *");
			}
			System.out.println(" "); 
		}
		
		
	}
	
	
	void hollow(int number){
		for(int i=1;i<=number;i++){
			for(int j=1;j<=number;j++){
				if(i==1 || j==1|| i==number || j==number){
				System.out.print(" *");
				}
				else{
					System.out.print("  ");
				}
			}
			System.out.println(" ");
		}
		
	}
	
	void hollowpyramid(int number){
		
		
	}
}
class DiamondHollowsqquareANDpyramid{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
	
		System.out.println("Enter tha start values:");
		int number= sc.nextInt();
		Diamond obj=new Diamond();
		obj.diamond(number);
		obj.hollow(number);
		
	}
}