class MathMethod{
	public static void main(){
		int number=5;
		int number1=3;
		System.out.println(Math.min(number,number1));
		System.out.println(Math.max(number,number1));
		System.out.println(Math.abs(-4.8)); //negative value to positive
		System.out.println(Math.sqrt(64));//64=8*8,4=2*2,
		System.out.println(Math.pow(number,number1));//5*5*5=125
		
		
		// rounding 
		System.out.println(Math.round(4.2));// int 
		System.out.println(Math.ceil(4.6));//
		System.out.println(Math.floor(4.5));
		int round=(int)(Math.random()*100);
		System.out.println(round);
	}
}