
/* 
Q2. Vehicle Management
Create Vehicle parent class and Car, Bike child classes.
- Create same method start().
- Display different starting methods.

*/
import java.util.Scanner;

class Vehicle {
	int vehicleNumber;

	Vehicle(int vehicleNumber) {
		this.vehicleNumber = vehicleNumber;

	}
}

class Car extends Vehicle {
	void Start(int vehicleNumber) {
		super(vehicleNumber);
		System.out.println("Car  vehicle number " + super.vehicleNumber);

	}
}

class Bike extends Vehicle {
	void Start(int vehicleNumber) {
		super(vehicleNumber);
		System.out.println("bike  vehicle number " + super.vehicleNumber);

	}

}

class VehicleManagement {
	public static void main(String[] args) {
		Car obj = new Car();
		obj.Start();
		Bike obj1 = new Bike();
		obj.Start();
	}
}