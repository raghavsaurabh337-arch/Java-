/* Q3. Employee Salary
Create Employee parent class and Manager, Developer child classes.
- Create same method calculateSalary().
- Calculate different salaries using overriding.

*/

class Employee{
	void calculateSalary(){
	System.out.println("Employee Slary");
	}
	
}
class Manager extends Employee{
	
	void calculateSalary(){
		System.out.println("manage salary: "+ 2322);
		
	}
}
class Developer extends Employee{
	void calculateSalary(){
		System.out.println("Developer salary: "+ 876876);
		
	}
}
class EmployeeSalary{
	public static void main(String[] args){
		Manager obj=new Manager();
		obj.calculateSalary();
		Developer obj1=new Developer();
		obj1.calculateSalary();
		
		
	}
	
	
	
}