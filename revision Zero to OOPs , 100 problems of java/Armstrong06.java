	/* Armstrong number (also within a range)*/
	import java.util.*;
	class Armstrong06{
	public static void main(String[] ags){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter tha values of number: ");
		int number=sc.nextInt();
		
		int sum=0;
		double power;
		
		
		String str= String.valueOf(number);
		for(int i=0;i<str.length();i++){
			int digit = str.charAt(i) - '0';
			power=Math.pow(digit,str.length());
			sum += (int) power;
		}
		
		if(sum==number){
			System.out.println( "Armstrong number");
			
		}
		else{
			System.out.println( "Armstrong not number");
			
		}
	}
	}