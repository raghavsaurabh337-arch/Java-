/* Create a Student class with private variables name, age, and rollNumber. Use getter and setter methods to set and display student details.
*/
class Student{
	private String name="saurabh singh raghva";
	private int age=23;
	private int rollNumber=
	334;
	String getName(){
		return name;
		
	}
	int getAge(){
		return age;
		
	}
	int getRollnumber(){
		return rollNumber;
		
	}
	
	/*void setAge(String name,int age,int rollNumber){
		this.name=name;
		this.age=age;
		this.rollNumber=rollNumber;*/
		
	
	void display(){
		System.out.println("Student Age : "+getName());
		System.out.println("Student Age : "+getAge());
		System.out.println("Student Age : "+getRollnumber());
		
		
		
	}
}
class GetterAndSetterMethod{
	public static void main(String[] arghs){
		Student obj=new Student();
		// update age;
		//obj.setAge(34);
		obj.display();
		
	}
}