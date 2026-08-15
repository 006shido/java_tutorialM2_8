package module2;

import java.util.Scanner;

class Students
{
    String name;
    int rollNo;
    String course;

    void setDetails(String name, int rollNo, String course)
    {
        this.name = name;
        this.rollNo = rollNo;
        this.course = course;
    }

    void displayDetails()
    {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course);
    }
}

class StudentAccount extends Students
{
    double collegeFee;

    void setCollegeFee(double collegeFee)
    {
        this.collegeFee = collegeFee;
    }

    void displayCollegeFee()
    {
        System.out.println("College Fee: " + collegeFee);
    }
}

class Hosteller extends StudentAccount
{
    double hostelFee;
    double messFee;

    void setHostelFee(double hostelFee)
    {
        this.hostelFee = hostelFee;
    }

    void setMessFee(double messFee)
    {
        this.messFee = messFee;
    }

    void display()
    {
        displayDetails();
        displayCollegeFee();

        System.out.println("Hostel Fee: " + hostelFee);
        System.out.println("Mess Fee: " + messFee);

        double total = collegeFee + hostelFee + messFee;

        System.out.println("Total Fee: " + total);
    }
}

class DayScholar extends StudentAccount
{
    double busFee;

    void setBusFee(double busFee)
    {
        this.busFee = busFee;
    }

    void display()
    {
        displayDetails();
        displayCollegeFee();

        System.out.println("Bus Fee: " + busFee);

        double total = collegeFee + busFee;

        System.out.println("Total Fee: " + total);
    }
}

public class studentManagement
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // HOSTELLER

        Hosteller h = new Hosteller();

        System.out.println("Enter Hosteller Details");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Roll No: ");
        int rollNo = sc.nextInt();

        sc.nextLine();

        System.out.print("Course: ");
        String course = sc.nextLine();

        System.out.print("College Fee: ");
        double collegeFee = sc.nextDouble();

        System.out.print("Hostel Fee: ");
        double hostelFee = sc.nextDouble();

        System.out.print("Mess Fee: ");
        double messFee = sc.nextDouble();

        h.setDetails(name, rollNo, course);
        h.setCollegeFee(collegeFee);
        h.setHostelFee(hostelFee);
        h.setMessFee(messFee);


        // DAY SCHOLAR

        DayScholar d = new DayScholar();

        sc.nextLine();

        System.out.println("\nEnter Day Scholar Details");

        System.out.print("Name: ");
        name = sc.nextLine();

        System.out.print("Roll No: ");
        rollNo = sc.nextInt();

        sc.nextLine();

        System.out.print("Course: ");
        course = sc.nextLine();

        System.out.print("College Fee: ");
        collegeFee = sc.nextDouble();

        System.out.print("Bus Fee: ");
        double busFee = sc.nextDouble();

        d.setDetails(name, rollNo, course);
        d.setCollegeFee(collegeFee);
        d.setBusFee(busFee);


        // DISPLAY HOSTELLER

        System.out.println("\n===== HOSTELLER =====");

        h.display();


        // DISPLAY DAY SCHOLAR

        System.out.println("\n===== DAY SCHOLAR =====");

        d.display();

        sc.close();
    }
}
