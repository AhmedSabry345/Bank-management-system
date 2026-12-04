package team3;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Employee extends Person {
    private static int employeeCounter = 101;

    private String employeeId;
    private String position;
    protected double baseSalary;
    protected double bonus;
    protected double deductions;
    private Date hireDate;

    public Employee(String firstName, String lastName,
                    String nationalId, String phone, String email,
                    String username, String password,
                    String position, String branchId,
                    double baseSalary, Date hireDate) {
        super(firstName, lastName, nationalId, phone, email, username, password);
        this.employeeId = "E-" + employeeCounter;
        setPosition(position);
        setBaseSalary(baseSalary);
        setHireDate(hireDate);
        this.bonus = 0;
        this.deductions = 0;
        employeeCounter++; // العداد يزيد هنا بس بعد ما كل بيانات الموظف تعدي من الـ Validation بنجاح
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        if (isBlank(position)) {
            throw new IllegalArgumentException("Position cannot be empty.");
        }
        this.position = position.trim();
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        if (baseSalary < 0) {
            throw new IllegalArgumentException("Base salary cannot be negative.");
        }
        if (baseSalary + this.bonus - this.deductions < 0) {
            throw new IllegalArgumentException("Net salary cannot be negative.");
        }
        this.baseSalary = baseSalary;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        if (bonus < 0) {
            throw new IllegalArgumentException("Bonus cannot be negative.");
        }
        this.bonus = bonus;
    }

    public double getDeductions() {
        return deductions;
    }

    public void setDeductions(double deductions) {
        if (deductions < 0) {
            throw new IllegalArgumentException("Deductions cannot be negative.");
        }
        if (this.baseSalary + this.bonus - deductions < 0) {
            throw new IllegalArgumentException("Deductions cannot make the net salary negative.");
        }
        this.deductions = deductions;
    }

    public Date getHireDate() {
        return new Date(hireDate.getTime());
    }

    public void setHireDate(Date hireDate) {
        if (hireDate == null) {
            throw new IllegalArgumentException("Hire date cannot be null.");
        }
        this.hireDate = new Date(hireDate.getTime());
    }

    public double getNetSalary() {
        return baseSalary + bonus - deductions;
    }

    public void view_salary_details() {
        System.out.println("----- Salary Details -----");
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Base Salary : " + baseSalary);
        System.out.println("Bonus       : " + bonus);
        System.out.println("Deductions  : " + deductions);
        System.out.println("Net Salary  : " + getNetSalary());
    }

    public void viewProfile() {
        System.out.println("----- Employee Profile -----");
        System.out.println("Person ID   : " + getPersonId());
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Name        : " + getFullName());
        System.out.println("Position    : " + position);
        System.out.println("Email       : " + getEmail());
        System.out.println("Phone       : " + getPhone());
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MMM/yyyy");
        String formattedDate = (hireDate == null) ? "N/A" : formatter.format(hireDate);
        System.out.println("Hire Date   : " + formattedDate);
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}