/* static variable, method and block; object counter */

class Student{
	static String name;
	static 	int count=0;
	
	static{
		
	}
	Student(){
		count++;
		
		
	}
	  static void displayCount() {
        System.out.println("Total Objects: " + count);
    }

    void display() {
        System.out.println("College: " + name);
    }
}
class StaticVariableMethod{
	
	public static void main(String[] srga){
		 Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.display();
        s2.display();
        s3.display();

        Student.displayCount();
		
	}

}