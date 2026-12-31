/* Constructors: default, parameterized and overloaded */

class Constructors{
	Constructors(){
		System.out.println("default Constructors");
	}
	Constructors(int number){
		System.out.println(number);
		
	}
	Constructors(int number,int numbersecond){
		System.out.println(number+" "+numbersecond);
		
	}
	public static void main(String[] args){
		Constructors obj1 = new Constructors();

    Constructors obj2 = new Constructors(12);

    Constructors obj3 = new Constructors(12, 34);
		
	}
	

}

