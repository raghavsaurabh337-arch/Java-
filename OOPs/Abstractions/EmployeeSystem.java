/* Q5. Create an abstract class Employee with variables employeeName and salary. Create an abstract method calculateSalary() and implement it in Manager and Developer classes.
*/
abstract class Employee{
	
	String employeeName;
	long salary;
	
	abstract void  calculateSalary(String employeeName,long salary);
}
class Manager extends Employee {	
	void  calculateSalary(String employeeName,long salary){
		System.out.println(employeeName+"  "+salary);	
		
	}
	
}
class Developer extends Employee{
	 void  calculateSalary(String employeeName,long salary){
		System.out.println(employeeName+"  "+salary);
	 }
	
}

class EmployeeSystem{
public static void main(String[] args){
	Manager obj=new Manager();
	obj.calculateSalary("Sauarabh",700);
	Developer obj1=new Developer();
	obj1.calculateSalary("pyal",677);
}
}	