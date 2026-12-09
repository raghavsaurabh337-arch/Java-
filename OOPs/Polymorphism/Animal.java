/*class Q1. Animal Sound
Create Animal parent class and Dog, Cat child classes.
- Create same method animalSound().
- Display different sounds using method overriding.
*/

class Dog{
	void animalSound(){
	System.out.println("this is DOg");
	}
	
}
class Cat {
	void animalSound(){
	System.out.println("This is Cat classs ");
	}
}
class Animal {
public static void main(String [] arg){
		Dog obj=new Dog();
		obj.animalSound();
		Cat obj1=new Cat();
		obj1.animalSound();
		obj1.animalSound();
}
}