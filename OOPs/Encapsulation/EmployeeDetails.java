/*
3. Employee Details
Create an Employee class with private variables employeeName, employeeId, and salary. Use getter and setter methods. Salary must be greater than zero.
*/
 class Employee{
	 private String employeeName="Rohit";
	 private int employeeId=232;
	 private double salary=15202;
	 String getemployeeName(){
		 return employeeName;
	 }
	 int getemployeeId(){
		 return employeeId;
	 }
	double getsalary(){
		return  salary;
	}
	
	
	// setter methods
	
	void setsalary(double salary){
		if(salary>0 ){
			this.salary=salary;
			//display();
		}
		else{
			  System.out.println("Zore balance.");
		}
	}
	
	void display(){
		System.out.println("Employee name: "+getemployeeName());
		System.out.println("Employee Id: "+getemployeeId());
		System.out.println("Employee salary: "+getsalary());
	}
	
 }
 class 	EmployeeDetails{
	 public static void main(String[] args){
		 Employee obj=new Employee();
		 
		 obj.display();
		 
		 
	 }
 }