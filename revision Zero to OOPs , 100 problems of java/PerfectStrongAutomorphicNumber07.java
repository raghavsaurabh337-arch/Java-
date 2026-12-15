/* Perfect number, Strong number and
Automorphic number*/
import java.util.*;
class PerfectStrongAutomorphicNumber07 {
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter tha values of number");
		int number=sc.nextInt();
		
		// perfect
		int sum=0;
		for(int i=1;i<number-1;i++){
			
			if(number%i==0){
				sum+=i;
				
				System.out.println("  factor: "+i);
			}	
			
		}
				System.out.println(" total of factor number: "+sum);
		
		if(number==sum){
				System.out.println("Number  perfect");
			}
			else{
				System.out.println("Number not perfect");
			}
			
			
	// Strong number
				int su=0;
				String str=String.valueOf(number);
				for(int i=0;i<str.length();i++){
					
					int digit=str.charAt(i)-'0';
					int fact=1;
					for(int j=digit;j>0;j--){
						fact=fact*j;
					
					}
					su+=fact;
					
				}
				if(number==su){
					System.out.println("Number is strong number");
				}
				else {
					System.out.println("Number is not  strong number");
					
				}
				
		// Automorphic
		
		int square=number*number;
		
		System.out.println("Number of square : "+square);   

		
	}
}