/*Q7. HYBRID INHERITANCE – HOSPITAL MANAGEMENT

Parent Class: Hospital
Variables: hospitalName, address

Child Class: Doctor extends Hospital
Variables: doctorId, doctorName, specialization, salary

Interface 1: Treatment
- checkPatient()
- prescribeMedicine()
- performTreatment()

Interface 2: Salary
- calculateSalary()
- applyBonus()

Final Class:
SeniorDoctor extends Doctor implements Treatment, Salary

Requirements:
1. Use parameterized constructors.
2. Use super() for inherited variables.
3. Display complete doctor details.
4. Check patient and prescribe medicine.
5. Perform patient treatment.
6. Calculate salary and apply bonus.
7. Implement all interface methods.
8. Use method overriding.*/
class Hospital {
    String hospitalName;
    String address;

    Hospital(String hospitalName, String address) {
        this.hospitalName = hospitalName;
        this.address = address;
    }
}

class Doctor extends Hospital {
    int doctorId;
    String doctorName;
    String specialization;
    double salary;

    Doctor(String hospitalName, String address, int doctorId,
            String doctorName, String specialization, double salary) {

        super(hospitalName, address);

        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.salary = salary;
    }

}

interface Treatment {
    void checkPatient();

    void prescribeMedicine();

    void performTreatment();

}

interface Salary {
    void calculateSalary();

    void applyBonus();

}

class SeniorDoctor extends Doctor implements Treatment, Salary {
    SeniorDoctor(String hospitalName, String address,
            int doctorId, String doctorName,
            String specialization, double salary) {

        super(hospitalName, address, doctorId,
                doctorName, specialization, salary);
    }

    void displayDoctorDetails() {
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Address: " + address);
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Doctor Name: " + doctorName);
        System.out.println("Specialization: " + specialization);
        System.out.println("Salary: " + salary);
    }

    public void checkPatient() {
        System.out.println("Patient Checked");
    }

    public void prescribeMedicine() {
        System.out.println("Medicine Prescribed");

    }

    public void performTreatment() {
        System.out.println("Patient Treatment Completed");

    }

    public void calculateSalary() {
        System.out.println("Total Salary: " + salary);

    }

    public void applyBonus() {
        double bonus = salary * 0.10;
        System.out.println("Bonus: " + bonus);
        System.out.println("Salary With Bonus: " + (salary + bonus));

    }

    public static void main(String[] args) {
        SeniorDoctor obj = new SeniorDoctor(
                "MAX", "Delhi", 101,
                "Saurabh", "Cardiologist", 80000);

        obj.displayDoctorDetails();
        obj.checkPatient();
        obj.prescribeMedicine();
        obj.performTreatment();
        obj.calculateSalary();
        obj.applyBonus();

    }
}