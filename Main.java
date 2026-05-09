// Base Class

class Employee {

    String name;

    int employeeId;

    double salary;


    // Constructor

    Employee(String name, int employeeId, double salary) {

        this.name = name;

        this.employeeId = employeeId;

        this.salary = salary;

    }


    // Method to display common details
    
void displayDetails() {

        System.out.println("Name: " + name);

        System.out.println("Employee ID: " + employeeId);

    }


    // Method to calculate salary (to be overridden)

    double calculateSalary() {

        return salary;

    }

}


// Full Time Employee Class
class FullTimeEmployee extends Employee {

    double bonus;


    FullTimeEmployee(String name, int employeeId, double salary, double bonus) {

        super(name, employeeId, salary);

        this.bonus = bonus;

    }


    // Overriding method

    double calculateSalary() {

        return salary + bonus;

    }


    void displayDetails() {

        super.displayDetails();

        System.out.println("Type: Full Time Employee");

        System.out.println("Bonus: " + bonus);

        System.out.println("Total Salary: " + calculateSalary());

        System.out.println("---------------------------");

    }

}


// Part Time Employee Class
class PartTimeEmployee extends Employee {

    int hoursWorked;

    double hourlyRate;


    PartTimeEmployee(String name, int employeeId, int hoursWorked, double hourlyRate) {
        super(name, employeeId, 0);

        this.hoursWorked = hoursWorked;

        this.hourlyRate = hourlyRate;

    }



    // Overriding method

    double calculateSalary() {

        return hoursWorked * hourlyRate;

    }


    void displayDetails() {

        super.displayDetails();

        System.out.println("Type: Part Time Employee");

        System.out.println("Hours Worked: " + hoursWorked);

        System.out.println("Hourly Rate: " + hourlyRate);

        System.out.println("Total Salary: " + calculateSalary());

        System.out.println("---------------------------");

    }

}


// Main Class
public class Main {

    public static void main(String[] args) {


        FullTimeEmployee emp1 = new FullTimeEmployee("Abhishek", 101, 30000, 5000);

        FullTimeEmployee emp2 = new FullTimeEmployee("Rahul", 102, 35000, 4000);


        PartTimeEmployee emp3 = new PartTimeEmployee("Priya", 201, 5, 500);

        PartTimeEmployee emp4 = new PartTimeEmployee("Ankit", 202, 6, 400);


        emp1.displayDetails();

        emp2.displayDetails();

        emp3.displayDetails();

        emp4.displayDetails();

    }

}




