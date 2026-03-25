public class EmployeeManagementSystem { 
    public static void main(String[] args) { 
        Address addr1 = new Address("Bangalore", "Karnataka"); 
        Address addr2 = new Address("Hyderabad", "Telangana"); 
        Employee emp1 = new FullTimeEmployee(101, "Shalini", addr1, 
50000); 
        Employee emp2 = new PartTimeEmployee(102, "Shankar", addr2, 
80, 300); 
        emp1.displayDetails(); 
        System.out.println("---------------------------------"); 
        emp2.displayDetails(); 
        System.out.println("---------------------------------"); 
        System.out.println("Total Employees : " + 
Employee.getEmployeeCount()); 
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
    public int getId() { 
        return id; 
    } 
    public String getName() { 
        return name; 
    } 
    public Address getAddress() { 
        return address; 
    } 
    public static int getEmployeeCount() { 
        return employeeCount; 
    } 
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
    public FullTimeEmployee(int id, String name, Address address, 
double monthlySalary) { 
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
        System.out.println("Employee Type : Part Time"); 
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
    public PartTimeEmployee(int id, String name, Address address, int 
hoursWorked, double ratePerHour) { 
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
        System.out.println("Employee Type : Full Time"); 
        System.out.println("ID            : " + getId()); 
        System.out.println("Name          : " + getName()); 
        System.out.println("Address       : " + getAddress().getAddress()); 
        System.out.println("Salary        : " + calculateSalary()); 
        System.out.println("Bonus         : " + calculateBonus()); 
    } 
}