/* Q2. Employee Salary:** Create an Employee class with employee ID and name. Create a Manager class that inherits Employee and adds department and salary.
*/
class Employee{
	int employeeId=1021;
	String EmployeeName="pyal kumari";
}
class Manager extends Employee{
	String department="Management";
		double salary=23121;
	public static void main(String[] args){
		
		Manager obj=new Manager();
		System.out.println("employeeId: "+obj.employeeId+" EmployeeName: "+ obj.EmployeeName+"  department employee: "+obj.department+"  Employee Salary: "+ obj.salary );
		
	}
}