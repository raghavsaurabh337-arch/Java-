/* Java Inheritance – 5 Practice Questions
Q1. Multiple Inheritance – College Management
- Interfaces: Student, Sports.
- Class: CollegeStudent.
- Display student and sports details.


*/

interface Student{
	void Student();
		
	
}
interface Sports{
	 void Sports();
		
}
class CollegeStudent implements Student, Sports{
	
	public void Student(){
		System.out.println("Studen details");
	}
	
	public void Sports(){
		System.out.println("sports details");
	}
	public static void main(String[] args){
		CollegeStudent obj =new CollegeStudent();
		obj.Student();
		obj.Sports();
		
		
	}
}
