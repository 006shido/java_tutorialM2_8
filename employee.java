package module2;

import java.util.Scanner;

class Employee7
{
    String name1;
    String address;
    int age;
    long mob;
    double salary;
	public String name;

    void printSalary()
    {
        System.out.println("Salary: " + salary);
    }
}

class Officer extends Employee7
{
    Officer() {
		super();
		// TODO Auto-generated constructor stub
	}

	String specialization;

    void printSpecialization()
    {
        System.out.println("Specialization: " + specialization);
    }
}

class Manager extends Employee7
{
    Manager() {
		super();
		// TODO Auto-generated constructor stub
	}

	String department;

    void printDepartment()
    {
        System.out.println("Department: " + department);
    }
}

public class employee
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Officer o = new Officer();

        System.out.println("Enter Officer Details");

        System.out.print("Name: ");
        o.name1 = sc.nextLine();

        System.out.print("Address: ");
        o.address = sc.nextLine();

        System.out.print("Age: ");
        o.age = sc.nextInt();

        System.out.print("Mobile: ");
        o.mob = sc.nextLong();

        System.out.print("Salary: ");
        o.salary = sc.nextDouble();

        sc.nextLine();

        System.out.print("Specialization: ");
        o.specialization = sc.nextLine();


        Manager m = new Manager();

        System.out.println("\nEnter Manager Details");

        System.out.print("Name: ");
        m.name1 = sc.nextLine();

        System.out.print("Address: ");
        m.address = sc.nextLine();

        System.out.print("Age: ");
        m.age = sc.nextInt();

        System.out.print("Mobile: ");
        m.mob = sc.nextLong();

        System.out.print("Salary: ");
        m.salary = sc.nextDouble();

        sc.nextLine();

        System.out.print("Department: ");
        m.department = sc.nextLine();


        System.out.println("\n===== OFFICER DETAILS =====");

        System.out.println("Name: " + o.name1);
        System.out.println("Address: " + o.address);
        System.out.println("Age: " + o.age);
        System.out.println("Mobile: " + o.mob);
        o.printSalary();
        o.printSpecialization();


        System.out.println("\n===== MANAGER DETAILS =====");

        System.out.println("Name: " + m.name1);
        System.out.println("Address: " + m.address);
        System.out.println("Age: " + m.age);
        System.out.println("Mobile: " + m.mob);
        m.printSalary();
        m.printDepartment();

        sc.close();
    }
}
