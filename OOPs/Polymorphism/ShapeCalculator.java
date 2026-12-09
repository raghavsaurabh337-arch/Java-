/* Q4. Shape Calculator
Create Shape class.
- Create area() method.
- Overload area() for Circle, Rectangle and Square calculations using different parameters.
*/

class Shape{
	void area(int number){
		int square=number*number;
		System.out.println("Square"+square);
	}
	void area(int length, int weigth){
		int rectangler=(length*weigth);
		System.out.println("Rectangle "+rectangler);
	}
	void area(double number){
		final double pi=3.14;
		double cricle=pi*(number*number);
		System.out.println("Circle"+cricle);
	}
	
}
class ShapeCalculator{
	public static void main(String[] args){
		Shape obj=new Shape();
		obj.area(3,2);
		
	}
}
