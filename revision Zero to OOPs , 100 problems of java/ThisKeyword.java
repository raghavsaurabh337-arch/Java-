/*  The this keyword (3 uses) and method chaining	*/

class Student{
	String name;
	int id;
	Student(String name,int id){
		this.name=name;
		this.id=id;
		
	}
	    void display() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.id);
        this.show();
    }
	 void show() {
        System.out.println("Student Details");
    }
	
}




class ThisKeyword{
	public static void main(String[] args){
		Student sc=new Student("saurabh ",989);
		sc.display();
	}
	
}