/*## 1. Single Inheritance
**Q1. Person Details:** Create a Person class with name and age. Create a Student class that inherits Person. Display student details.
*/

class Person {
	String name = "saurabh";
	int age = 34;
}

class Student extends Person {
	public static void main(String[] args) {
		Student obj = new Student();
		System.out.println("Name  " + obj.name + "  Age  " + obj.age);

	}
}