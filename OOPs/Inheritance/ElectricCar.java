/* ## 2. Multilevel Inheritance
**Q3. Vehicle System:** Create Vehicle, Car, and ElectricCar classes. Use multilevel inheritance and display all properties.
*/

class Vehicle{
	String vehicleName="PQE123RTZQ987";
}
class Car extends Vehicle{
	String name="THAR";
	String color="RED";
	
}

class ElectricCar extends Car{
	public static void main(String[] ags){
		ElectricCar obj=new ElectricCar();
		System.out.println(obj.name+"  "+obj.color+"  "+obj.vehicleName);
		
	}
}