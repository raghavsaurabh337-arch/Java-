/* 2. Create a Calculator class with a static method add() that takes two numbers and returns their sum.
*/
class Calculator{
	static int  add(){
		int number =23;
		int numberSecond=44;
		int sum=number+numberSecond;
		return sum;
	}
}
class CalculatorStaticMethodReurns{
public static void main(String [] args){
	int results=Calculator.add();
	System.out.println(results);
	
}
}