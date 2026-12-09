/* 5. MULTILEVEL INHERITANCE – ONLINE SHOPPING
Create Product, ElectronicProduct, and SmartPhone classes.
Requirements:
- Product: ID, name, price.
- ElectronicProduct: warranty, brand.
- SmartPhone: RAM, storage, battery capacity.
- Calculate discount and final price.
- Display all properties.
*/
import java.util.*;
class Product{
	int Id;
	String name;
	int price;
	void ProductInput(int id, String name, int price){
		
		this.Id=id;
		this.name=name;
		this.price=price;
		
	}
}
class ElectronicProduct extends Product{
	int warranty;
	String brand;
	void ElectronicProductInput(int warranty, String brand){
		//super(Id,name,price);
		this.warranty=warranty;
		this.brand=brand;
		
	}
}
class SmartPhone extends ElectronicProduct{
	int ram;
	int storage;
	int batteryCapacity;
	void SmartPhoneInput(int ram, int storage, int batteryCapacity) {

    if(ram == 4 || ram == 8 || ram == 12) {
        this.ram = ram;
    }
    else {
        System.out.println("Please check RAM size");
		
    }
	
    if(storage == 64 || storage == 128 || storage == 256) {
        this.storage = storage;
    }
    else {
        System.out.println("Please check storage size");
    }

    this.batteryCapacity = batteryCapacity;
}
}

class OnlineShopping extends SmartPhone{
	
	void display(){
		//super(ram,storage,batteryCapacity);
		System.out.println("id "+Id);
		System.out.println("Name "+name);
		System.out.println("price "+price);
		System.out.println("warranty "+warranty);
		System.out.println("brand "+brand);
		System.out.println("ram "+ram);
		System.out.println("storage "+storage);
		System.out.println("batteryCapacity "+batteryCapacity);
		
	}
	public static void main(String[] ags){
		OnlineShopping obj=new OnlineShopping();
		obj.ProductInput(12,"phone",12234);
		obj.ElectronicProductInput(1,"apply");
		obj.SmartPhoneInput(7,128,5000);
		obj.display();
		
	}
}