/*

6. HIERARCHICAL INHERITANCE – BANK EMPLOYEES
Create BankEmployee as parent and Manager, Cashier, Accountant as child classes.
Requirements:
- Common employee ID, name, salary.
- Manager: approve loans.
- Cashier: deposit and withdrawal.
- Accountant: calculate interest.
- Override work() in all child classes.

*/


class BankEmployee {
    int employeeId;
    String employeeName;
    double salary;

    BankEmployee(int employeeId, String employeeName, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    void work() {
        System.out.println("Bank Employee Working");
    }
}

class Manager extends BankEmployee {
    boolean approve;

    Manager(int employeeId, String employeeName, double salary, boolean approve) {
        super(employeeId, employeeName, salary);
        this.approve = approve;
    }

    
    void work() {
        System.out.println("Employee ID: " + employeeId +
                "\nEmployee Name: " + employeeName +
                "\nSalary: " + salary +
                "\nLoan Approved: " + approve);
    }
}

class Cashier extends BankEmployee {
    double deposit;
    double withdrawal;

    Cashier(int employeeId, String employeeName, double salary,
            double deposit, double withdrawal) {
        super(employeeId, employeeName, salary);
        this.deposit = deposit;
        this.withdrawal = withdrawal;
    }

    @Override
    void work() {
        System.out.println("Employee ID: " + employeeId +
                "\nEmployee Name: " + employeeName +
                "\nSalary: " + salary +
                "\nDeposit: " + deposit +
                "\nWithdrawal: " + withdrawal);
    }
}

class Accountan extends BankEmployee {
    double calculate;

    Accountan(int employeeId, String employeeName, double salary, double calculate) {
        super(employeeId, employeeName, salary);
        this.calculate = calculate;
    }

    @Override
    void work() {
        System.out.println("Employee ID: " + employeeId +
                "\nEmployee Name: " + employeeName +
                "\nSalary: " + salary +
                "\nInterest Calculated: " + calculate);
    }
}

class Accountant {
    public static void main(String[] args) {

        Manager m = new Manager(12, "Saurabh", 50000, true);
        Cashier c = new Cashier(13, "Rahul", 30000, 5000, 2000);
        Accountan a = new Accountan(14, "Amit", 40000, 2500);

        System.out.println("----- MANAGER -----");
        m.work();

        System.out.println("\n----- CASHIER -----");
        c.work();

        System.out.println("\n----- ACCOUNTANT -----");
        a.work();
    }
}
