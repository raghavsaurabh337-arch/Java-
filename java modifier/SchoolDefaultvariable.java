/* 9. Create a School class with a default variable schoolName. Access it from another class in the same package.
*/

class School{
	String schoolName="J.J. High School poothri kalana bulandsharh";
	
}   

class SchoolDefaultvariable{
public static void main(String[] args){
	School obj=new School();
	System.out.println(obj.schoolName);
}
}