/* 
4. MULTILEVEL INHERITANCE – COLLEGE MANAGEMENT
Create Person, Teacher, and HOD classes.
Requirements:
- Person: name, age, address.
- Teacher: employee ID, subject, salary.
- HOD: department name, total teachers, department budget.
- Use constructors and super().
- Display all inherited properties.
*/
class Person{
	Person(){
	String name="saurabh raghav";
	int age=24;
	String address="Poothri kalan";
	System.out.println("NAME:-"+name +",  AGE:-  "+age+",  address:-  "+address);
	}
}
class Teacher extends Person{
	int employeeId=0012;
	String subject="cloud computing";
	double salary=60500;
}
class HOD extends Teacher{
	String department="managemanet";
	int totalTeachers=1;
	int departmentBudget=1200500;
	public static void main(String[] args){
		HOD obj=new HOD();
		
		System.out.println("employeeId: " + obj.employeeId
    + ", subject Name: " + obj.subject
    + ", salary: " + obj.salary
    + ", department: " + obj.department
    + ", totalTeachers: " +obj. totalTeachers
    + ", departmentBudget: " + obj.departmentBudget);
		
	}
}




			/*chatgpt code*/
			
			
class Person {
    String name;
    int age;
    String address;

    Person(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }
}

class Teacher extends Person {
    int employeeId;
    String subject;
    double salary;

    Teacher(String name, int age, String address,
            int employeeId, String subject, double salary) {

        super(name, age, address);

        this.employeeId = employeeId;
        this.subject = subject;
        this.salary = salary;
    }
}

class HOD extends Teacher {
    String department;
    int totalTeachers;
    double departmentBudget;

    HOD(String name, int age, String address,
        int employeeId, String subject, double salary,
        String department, int totalTeachers, double departmentBudget) {

        super(name, age, address, employeeId, subject, salary);

        this.department = department;
        this.totalTeachers = totalTeachers;
        this.departmentBudget = departmentBudget;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Subject: " + subject);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
        System.out.println("Total Teachers: " + totalTeachers);
        System.out.println("Department Budget: " + departmentBudget);
    }

    public static void main(String[] args) {

        HOD obj = new HOD(
            "Saurabh Raghav", 24, "Poothri Kalan",
            12, "Cloud Computing", 60500,
            "Management", 10, 1200500
        );

        obj.display();
    }
}
