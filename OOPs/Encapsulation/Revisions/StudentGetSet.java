/*Q1. Student Class (Easy)
Create a Student class with private variables name and age. Use getter ans setter methods display student details.
*/

class Student{
	private String name;
	private int  age;
	Student(String name,int age){
		this.name=name;
		this.age=age;
	}
	
	String getName(){
		return name;
	}
	int getage(){
		return age;
	}
	void setname(String name, int age ){
		this.name=name;
		this.age=age;
		
	} 
	/*void setage(int age){
		this.age=age;
	}*/
	void display(){
		System.out.println("Name "+name+"  age  "+age);
	}
	

}
class StudentGetSet extends Student{
	StudentGetSet(String name, int age){
		super(name , age);
	}
public static void main(String[] args){
	StudentGetSet obj=new StudentGetSet("Raghav",67);	
	obj.display();
	obj.setname("saurabh ",322);
	obj.display();
	
}
}