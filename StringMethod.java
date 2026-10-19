class StringMethod {
	public static void main(String [] agrd){
		// concat:-
		String FirstName="Saurabh";
		String LastName="Raghav";
		FirstName=FirstName.concat(LastName);
		System.out.println(FirstName);
		
		//toUppercase()
		System.out.println(FirstName.toUpperCase());
		//toLowercase()
		System.out.println(FirstName.toLowerCase());
		
		
		
		// length Method
		System.out.println(FirstName.length());
		
		// chatAt()  position par kon si values ha 
		System.out.println(FirstName.charAt(3));
		System.out.println(LastName.charAt(4));
		
		
		
		// indexof
		String Indexof="Hello everyone my name saurabh"; // latter count krti ha ye
		System.out.println(Indexof.indexOf("my"));
		System.out.println(Indexof.charAt(5));  // whiteSpace count  
 
		
		
		
		
		

		
		
	}
}   