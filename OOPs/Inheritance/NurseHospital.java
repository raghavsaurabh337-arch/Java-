/*

7. HIERARCHICAL INHERITANCE – HOSPITAL
Create HospitalPerson as parent and Doctor, Patient, Nurse as child classes.
Requirements:
- Common name, age, ID.
- Doctor: specialization and fees.
- Patient: disease and room number.
- Nurse: shift and department.
- Override displayDetails().

*/

class HospitalPerson{
	String name;
	int age;
	int Id;
	HospitalPerson(String name,int age,int Id){
		this.name=name;
		this.age=age;
		this.Id=Id;
	}
	void displayDetails(){
		System.out.println("...............HOSPITAL.............");
	}
}
class Doctor extends HospitalPerson{
	String specialization;
	int fees;
	Doctor(String name,int age,int Id,String specialization,int fees){
		super(name,age, Id);
		this.specialization=specialization;
		this.fees=fees;
		
	}
	@Override
	void displayDetails(){
		System.out.println(".....Doctor......");
		System.out.println("Name: " + name +
        "\nAge: " + age +
        "\nID: " + Id +
        "\nSpecialization: " + specialization +
        "\nFees: " + fees);
	}	
}
class Patient extends HospitalPerson{
	String disease;
	int room;
	Patient(String name,int age,int Id,String disease,int room){
		super(name,age, Id);
		this.disease=disease;
		this.room=room;
	}
	@Override
	void displayDetails(){
		System.out.println(".........Patient......");
		System.out.println("Name: " + name +
        "\nAge: " + age +
        "\nID: " + Id +
        "\nDisease: " + disease +
        "\nRoom: " + room);
	}
}


	


class NurseHospital extends HospitalPerson{
	int shift;
	String department;
	NurseHospital(String name,int age,int Id,int shift,String department){
		super(name,age,Id);
		this.shift=shift;
		this.department=department;
		
	}
	@Override
	void displayDetails(){
		
		System.out.println("........ Nurse...........");
		
		System.out.println("Name: " + name +
        "\nAge: " + age +
        "\nID: " + Id +
        "\nShift: " + shift +
        "\nDepartment: " + department);
	}
	public static void main(String[] rga){
		Doctor d=new Doctor("Saurabh",12,1212,"ABC",1200);
		d.displayDetails();
		Patient p=new Patient("Saurabh",12,1212,"bukhar",101);
		p.displayDetails();
		NurseHospital n=new NurseHospital("Saurabh",12,1212,1,"HR");
		n.displayDetails();
	}
}