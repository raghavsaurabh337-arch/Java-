/* 4. Create an Employee class with a static variable companyName and a non-static variable employeeName. Display both.
*/
class Employee{
	static String companyName="HCL";
	String employeeName="Saurabh";
	void display(){
		System.out.println(employeeName);
		System.out.println(companyName);
	}
}

class EmployeeStaticOrNonStaticVaribale{
	public static void main(String [] args){
		Employee obj=new Employee();
		obj.display();
	}
}