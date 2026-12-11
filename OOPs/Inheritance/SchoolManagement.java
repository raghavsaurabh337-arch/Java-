/* Q1. School Management
Create two interfaces Teacher and Student.
Teacher: teach()
Student: study()
Create a class SchoolManagement implementing both interfaces.

*/

interface Teacher{
	void teach();
}
interface Student{
	void study();
}
class SchoolManagement implements Teacher,Student {
	public void teach(){
		System.out.println("Teacher....");
		
	}
	public void study(){
		System.out.println("Study...");
		
	}
	public static void main(String[] args){
		SchoolManagement obj=new SchoolManagement();
		obj.teach();
		obj.study();
		
	}
}

