/* Create an abstract class Animal with abstract method sound(). Create two child classes Dog and Cat and display their sounds using method overriding.*/
abstract class Animal{
	abstract void sound();
}
class Dog extends Animal{
	void sound(){
		System.out.println("Dog sounds");
	}

}
class Cat extends Animal{
	void sound(){
		System.out.println("cat sounds");
	}
}
class AnimalSound  {
	
	public static void main(String[] args){
		Cat obj=new Cat();
		obj.sound();
		Dog obj1=new Dog();
		obj1.sound();
		
		
	}
}