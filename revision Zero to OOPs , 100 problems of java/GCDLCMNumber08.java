/* GCD and LCM of two numbers */
import java.util.*;
class GCDLCMNumber08{
public static void main(String[] args){
	Scanner sc=new Scanner(System.in );
	System.out.println("Enter the number first ");
	int first=sc.nextInt();
	System.out.println("Enter the number seconds ");
	int seconds=sc.nextInt();
	
	// GCD Number 
	int gcd = 1;
	for(int i = 1; i <= first && i <= seconds; i++) {
		if(first % i == 0 && seconds % i == 0) {
			gcd = i;
		}
	}

	System.out.println("GCD: " + gcd);
	
	
	
	// LCM numbers
	
	int lcm=1;;
	for(int p=1;p<=10 && p<=10;p++){
		System.out.println("first number : "+ p*first + "  seconds number : "+ p*seconds);
		int  ff=p*first;
		
		if(ff%seconds==0 )
		{
			lcm=ff;
			break;
		}
	}
	System.out.println("LCM : "+lcm);
	
}
}