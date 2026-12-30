/*  Student class: array of objects and finding the topper */
import java.util.*;
class Student{
	String name;
	int rollno;
	int marks;
	public static void main(String[] args){
		Student s1=new Student();
		Student s2=new Student();
		Student s3=new Student();
		Student[] students={s1,s2,s3};
		
		s1.name="Saurabh";
		s1.rollno=012;
		s1.marks=89;
		
		s2.name="Raghav";
		s2.rollno=102;
		s2.marks=90;
		
		
		s3.name="bhavna ";
		s3.rollno=012;
		s3.marks=98;
		
		System.out.println("Name " + "               "+"Roll NO " + "         " + "Marks");
		for(int i=0;i<students.length;i++){
		
		System.out.println(students[i].name+"             "+students[i].rollno+"           "+students[i].marks);
		}
		
	}
		

}