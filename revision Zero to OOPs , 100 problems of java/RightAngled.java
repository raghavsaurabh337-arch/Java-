/* Right-angled triangle (stars, numbers and alphabets)*/
import java.util.*;
class RightAngled{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the values :");
		int n=sc.nextInt();
		
		// stars
		for(int i=0;i<n;i++){
			for(int j=0;j<=i;j++){
				System.out.print("* ");
			}
				System.out.println(" ");
		}
		
		
		// numbers
		for(int i=0;i<n;i++){
			for(int j=0;j<=i;j++){
				System.out.print(j);
			}
				System.out.println(" ");
		}
		
		
		// alphabets
		for(int i=0;i<n;i++){
			for(int j=0;j<=i;j++){
				System.out.print((char)('A'+j)+" ");
			}
				System.out.println(" ");
		}
	}

}


