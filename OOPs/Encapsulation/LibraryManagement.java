/* 6. Library Management
Create a Book class with private variables bookName, author, and availableCopies. Create issueBook() and returnBook() methods to manage book availability.
*/
import java.util.*;
class Book{
private int bookId=82365;
private String bookName="JAVA";
private String author="james golsing";
private int availableCopies=10;
   void issueBook(){
	   if(availableCopies>0){
		   this.availableCopies-=1;
		   System.out.println("YOU ARE BOOK ISSUES DETAIL: "+"Book Id, "+bookId+" Book Name, "+bookName+" Author,	 "+author);
	   }
	   else {
		   System.out.println("you are not availabiles book");
	   }
	    
	   
   }
   void returnBook(){
	   Scanner sc=new Scanner(System.in);
	   System.out.println("Enete tha book id");
	   int bookid=sc.nextInt();
	   if(bookId==bookid){
		   this.availableCopies+=1;
		   System.out.println("Submit the book");
		   
	   }
	   else {
		   System.out.println("Do'not match book Id");
	   }
	   
   }
}

class LibraryManagement{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		Book obj=new Book();
		System.out.println("1 on click book issue && 2 on click returnBook");
		System.out.println("Enter tha number");
		int number=sc.nextInt();
		if(number==1){
			obj.issueBook();
		}
		else if(number==2){
			obj.returnBook();
		}
		else{
			System.out.println("plz right tha number");
		}
		
	}
}