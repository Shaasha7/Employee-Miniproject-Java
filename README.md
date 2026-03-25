# Employee-Miniproject-Java
To design and implement an Object-Oriented Employee Management  System using Java. The program demonstrates core OOP concepts such as  interfaces, abstract classes, inheritance, polymorphism, encapsulation,  static members, and method overriding. It enables the management of full time and part-time employees, calculates salaries and bonuses
📌 Employee Management System (Java)
📖 Overview

This is a simple Employee Management System developed using Java to demonstrate core Object-Oriented Programming (OOP) concepts such as:

Abstraction
Inheritance
Polymorphism
Encapsulation
Interfaces

The system manages both Full-Time and Part-Time Employees, calculates salaries, bonuses, and displays employee details.

🚀 Features
👨‍💼 Manage multiple employee types
💰 Salary calculation based on employee type
🎁 Bonus calculation (different for full-time & part-time)
🏢 Company details display
📍 Address management using composition
🔢 Tracks total number of employees
🧠 OOP Concepts Used
Concept	Implementation
Abstraction	Employee abstract class
Inheritance	FullTimeEmployee, PartTimeEmployee
Interface	Payable
Polymorphism	Method overriding (calculateSalary, displayDetails)
Encapsulation	Private fields with getters
📂 Project Structure
EmployeeManagementSystem.java
 ├── Payable (Interface)
 ├── Address (Class)
 ├── Employee (Abstract Class)
 │    ├── FullTimeEmployee
 │    └── PartTimeEmployee
💻 Source Code
public class EmployeeManagementSystem { 
    public static void main(String[] args) { 
        Address addr1 = new Address("Bangalore", "Karnataka"); 
        Address addr2 = new Address("Hyderabad", "Telangana"); 

        Employee emp1 = new FullTimeEmployee(101, "Shalini", addr1, 50000); 
        Employee emp2 = new PartTimeEmployee(102, "Shankar", addr2, 80, 300); 

        emp1.displayDetails(); 
        System.out.println("---------------------------------"); 
        emp2.displayDetails(); 
        System.out.println("---------------------------------"); 

        System.out.println("Total Employees : " + Employee.getEmployeeCount()); 
    } 
}

interface Payable { 
    double calculateSalary(); 
} 

class Address { 
    private String city; 
    private String state; 

    public Address(String city, String state) { 
        this.city = city; 
        this.state = state; 
    } 

    public String getAddress() { 
        return city + ", " + state; 
    } 
} 

abstract class Employee implements Payable { 
    private int id; 
    private String name; 
    private Address address; 
    private static String companyName = "VNexus Solutions"; 
    private static int employeeCount = 0; 

    public Employee(int id, String name, Address address) { 
        this.id = id; 
        this.name = name; 
        this.address = address; 
        employeeCount++; 
    } 

    public int getId() { return id; } 
    public String getName() { return name; } 
    public Address getAddress() { return address; } 

    public static int getEmployeeCount() { return employeeCount; } 

    public final void showCompanyDetails() { 
        System.out.println("Company Name  : " + companyName); 
    } 

    public double calculateBonus() { 
        return calculateSalary() * 0.10; 
    } 

    public abstract void displayDetails(); 
} 

class FullTimeEmployee extends Employee { 
    private double monthlySalary; 

    public FullTimeEmployee(int id, String name, Address address, double monthlySalary) { 
        super(id, name, address); 
        this.monthlySalary = monthlySalary; 
    } 

    @Override 
    public double calculateSalary() { 
        return monthlySalary; 
    } 

    @Override 
    public void displayDetails() { 
        showCompanyDetails(); 
        System.out.println("Employee Type : Full Time"); 
        System.out.println("ID            : " + getId()); 
        System.out.println("Name          : " + getName()); 
        System.out.println("Address       : " + getAddress().getAddress()); 
        System.out.println("Salary        : " + calculateSalary()); 
        System.out.println("Bonus         : " + calculateBonus()); 
    } 
} 

class PartTimeEmployee extends Employee { 
    private int hoursWorked; 
    private double ratePerHour; 

    public PartTimeEmployee(int id, String name, Address address, int hoursWorked, double ratePerHour) { 
        super(id, name, address); 
        this.hoursWorked = hoursWorked; 
        this.ratePerHour = ratePerHour; 
    } 

    @Override 
    public double calculateSalary() { 
        return hoursWorked * ratePerHour; 
    } 

    @Override 
    public double calculateBonus() { 
        return calculateSalary() * 0.05; 
    } 

    @Override 
    public void displayDetails() { 
        showCompanyDetails(); 
        System.out.println("Employee Type : Part Time"); 
        System.out.println("ID            : " + getId()); 
        System.out.println("Name          : " + getName()); 
        System.out.println("Address       : " + getAddress().getAddress()); 
        System.out.println("Salary        : " + calculateSalary()); 
        System.out.println("Bonus         : " + calculateBonus()); 
    } 
}
▶️ How to Run

Save the file as:

EmployeeManagementSystem.java

Compile:

javac EmployeeManagementSystem.java

Run:

java EmployeeManagementSystem
📊 Sample Output
Company Name  : VNexus Solutions
Employee Type : Full Time
ID            : 101
Name          : Shalini
Address       : Bangalore, Karnataka
Salary        : 50000
Bonus         : 5000
---------------------------------
Company Name  : VNexus Solutions
Employee Type : Part Time
ID            : 102
Name          : Shankar
Address       : Hyderabad, Telangana
Salary        : 24000
Bonus         : 1200
---------------------------------
Total Employees : 2
✨ Future Enhancements
Add GUI (Swing/JavaFX)
Store data in database
Add employee search & update features
File handling for persistence
