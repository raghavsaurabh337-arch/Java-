/*Q4. Create an abstract class Shape with abstract method area(). Create child classes Circle and Rectangle and calculate their areas.*/

abstract class Shape{
	final double pi=3.14;
	abstract void  area();
}
class Circle extends Shape{
	
	void  area(){
		int number=23;
	 double calculate=pi*(number*number);
	 System.out.println(calculate);		
	}
	
}	

class Rectangle extends Shape{
	
	void  area(){
	int l=34,w=23;
	float calculate=2*(l*w);
	 System.out.println(calculate);
	}
}
class ShapeSystem{
public static void main(String[] args){
	Circle obj=new Circle();
	obj.area();

}
}