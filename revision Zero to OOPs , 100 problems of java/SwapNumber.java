/* Swap two numbers without using a third variable */
class SwapNumber{

public static void main(String[] args){

int firstnumber=12;
int secondnumber=20;
System.out.println("First number ; "+firstnumber);
System.out.println("second number ; "+secondnumber);
firstnumber = firstnumber + secondnumber;
secondnumber = firstnumber - secondnumber;
firstnumber = firstnumber - secondnumber;
System.out.println("Swaping  number ");
System.out.println("First number ; "+firstnumber);
System.out.println("second number ; "+secondnumber);


}
}
