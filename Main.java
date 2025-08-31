import java.util.Scanner;

abstract class Employee {
    private String firstName;
    private String lastName;
    private String ssn;

    public Employee() {}

    public Employee(String firstName, String lastName, String ssn) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ssn = ssn;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getSsn() { return ssn; }
    public void setSsn(String ssn) { this.ssn = ssn; }

    public abstract double getPaymentAmount();

    public String toString() {
        return "First Name: " + firstName + "\nLast Name: " + lastName + "\nSSN: " + ssn;
    }
}

class SalariedEmployee extends Employee {
    private double weeklySalary;

    public SalariedEmployee(String firstName, String lastName, String ssn, double weeklySalary) {
        super(firstName, lastName, ssn);
        this.weeklySalary = weeklySalary;
    }

    public double getWeeklySalary() { return weeklySalary; }
    public void setWeeklySalary(double weeklySalary) { this.weeklySalary = weeklySalary; }

    public double getPaymentAmount() {
        return weeklySalary;
    }

    public String toString() {
        return super.toString() + "\nWeekly Salary: $" + weeklySalary + "\nPayment Amount: $" + getPaymentAmount();
    }
}

class CommissionEmployee extends Employee {
    private double grossSales;
    private double commissionRate;

    public CommissionEmployee(String firstName, String lastName, String ssn, double grossSales, double commissionRate) {
        super(firstName, lastName, ssn);
        this.grossSales = grossSales;
        this.commissionRate = commissionRate;
    }

    public double getGrossSales() { return grossSales; }
    public void setGrossSales(double grossSales) { this.grossSales = grossSales; }

    public double getCommissionRate() { return commissionRate; }
    public void setCommissionRate(double commissionRate) { this.commissionRate = commissionRate; }

    public double getPaymentAmount() {
        return grossSales * commissionRate;
    }

    public String toString() {
        return super.toString() + "\nGross Sales: $" + grossSales + "\nCommission Rate: " + commissionRate + "\nPayment Amount: $" + getPaymentAmount();
    }
}

class HourlyEmployee extends Employee {
    private double hourlyWage;
    private double hours;

    public HourlyEmployee(String firstName, String lastName, String ssn, double hourlyWage, double hours) {
        super(firstName, lastName, ssn);
        this.hourlyWage = hourlyWage;
        this.hours = hours;
    }

    public double getHourlyWage() { return hourlyWage; }
    public void setHourlyWage(double hourlyWage) { this.hourlyWage = hourlyWage; }

    public double getHours() { return hours; }
    public void setHours(double hours) { this.hours = hours; }

    public double getPaymentAmount() {
        return hourlyWage * hours;
    }

    public String toString() {
        return super.toString() + "\nHourly Wage: $" + hourlyWage + "\nHours Worked: " + hours + "\nPayment Amount: $" + getPaymentAmount();
    }
}

class BasePlusCommissionEmployee extends CommissionEmployee {
    private double baseSalary;

    public BasePlusCommissionEmployee(String firstName, String lastName, String ssn, double grossSales, double commissionRate, double baseSalary) {
        super(firstName, lastName, ssn, grossSales, commissionRate);
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    public double getPaymentAmount() {
        return baseSalary + super.getPaymentAmount();
    }

    public String toString() {
        return super.toString() + "\nBase Salary: $" + baseSalary + "\nTotal Payment: $" + getPaymentAmount();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Employee[] payableEmployees = new Employee[6];

        for (int i = 0; i < payableEmployees.length; i++) {
            System.out.println("\nEnter employee type (1=Salaried, 2=Commission, 3=Hourly, 4=BasePlusCommission): ");
            int type = scanner.nextInt();
            scanner.nextLine();

            System.out.print("First Name: ");
            String firstName = scanner.nextLine();
            System.out.print("Last Name: ");
            String lastName = scanner.nextLine();
            System.out.print("SSN: ");
            String ssn = scanner.nextLine();

            switch (type) {
                case 1:
                    System.out.print("Weekly Salary: ");
                    double salary = scanner.nextDouble();
                    payableEmployees[i] = new SalariedEmployee(firstName, lastName, ssn, salary);
                    break;
                case 2:
                    System.out.print("Gross Sales: ");
                    double gross = scanner.nextDouble();
                    System.out.print("Commission Rate: ");
                    double rate = scanner.nextDouble();
                    payableEmployees[i] = new CommissionEmployee(firstName, lastName, ssn, gross, rate);
                    break;
                case 3:
                    System.out.print("Hourly Wage: ");
                    double wage = scanner.nextDouble();
                    System.out.print("Hours Worked: ");
                    double hours = scanner.nextDouble();
                    payableEmployees[i] = new HourlyEmployee(firstName, lastName, ssn, wage, hours);
                    break;
                case 4:
                    System.out.print("Gross Sales: ");
                    gross = scanner.nextDouble();
                    System.out.print("Commission Rate: ");
                    rate = scanner.nextDouble();
                    System.out.print("Base Salary: ");
                    double base = scanner.nextDouble();
                    payableEmployees[i] = new BasePlusCommissionEmployee(firstName, lastName, ssn, gross, rate, base);
                    break;
                default:
                    System.out.println("Invalid type. Try again.");
                    i--;
            }
        }

        System.out.println("\n--- Employee Details ---");
        for (Employee e : payableEmployees) {
            printEmployeeDetails(e);
            System.out.println();
        }

        System.out.println("\n--- Employee Payment Summary ---");
        for (Employee e : payableEmployees) {
            printEmployeeManual(e);
        }

        for (Employee e : payableEmployees) {
            if (e instanceof BasePlusCommissionEmployee) {
                BasePlusCommissionEmployee bpce = (BasePlusCommissionEmployee) e;
                double newBase = bpce.getBaseSalary() * 1.10;
                bpce.setBaseSalary(newBase);
            }
        }

        System.out.println("\n--- Updated Payment Info ---");
        for (Employee e : payableEmployees) {
            System.out.println(e.getFirstName() + " " + e.getLastName() + " - Payment: $" + e.getPaymentAmount());
        }
    }

    public static void printEmployeeDetails(Employee e) {
        System.out.println(e);
    }

    public static void printEmployeeManual(Employee e) {
        System.out.println("Name: " + e.getFirstName() + " " + e.getLastName());
        System.out.println("Payment Amount: $" + e.getPaymentAmount());
    }
}