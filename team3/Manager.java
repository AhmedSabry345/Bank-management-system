package team3;

import java.util.Date;

public class Manager extends Employee {

    private static final int MAX_EMPLOYEES = 50;

    private final double approvalLimit;
    private final Employee[] employees = new Employee[MAX_EMPLOYEES];
    private int employeeCount = 0;

    public Manager(String firstName, String lastName,
                   String nationalId, String phone, String email,
                   String username, String password,
                   String position, String branchId,
                   double baseSalary, Date hireDate,
                   double approvalLimit) {

        super(firstName, lastName, nationalId, phone, email,
                username, password, position, branchId, baseSalary, hireDate);

        if (approvalLimit < 0) {
            throw new IllegalArgumentException("Approval limit cannot be negative.");
        }
        this.approvalLimit = approvalLimit;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public Employee[] getTeam() {
        Employee[] team = new Employee[employeeCount];
        System.arraycopy(employees, 0, team, 0, employeeCount);
        return team;
    }

    // ------------------------------------------------------------------
    // Salary operations (with approvalLimit validation)
    // ------------------------------------------------------------------

    public boolean updateSalary(String employeeId, double newSalary) {
        Employee e = findEmployee(employeeId);
        if (e == null || newSalary <= 0) return false;

        // التحقق من مقدار الزيادة فقط مقابل الـ approvalLimit
        double raiseAmount = newSalary - e.baseSalary;
        if (raiseAmount > approvalLimit) return false;

        if (!isNetValid(newSalary, e.bonus, e.deductions)) return false;

        e.baseSalary = newSalary;
        return true;
    }

    public boolean addBonus(String employeeId, double amount) {
        Employee e = findEmployee(employeeId);
        if (e == null || amount <= 0 || amount > approvalLimit) return false;

        e.bonus += amount;
        return true;
    }

    public boolean addDeduction(String employeeId, double amount) {
        Employee e = findEmployee(employeeId);
        if (e == null || amount <= 0) return false;
        if (!isNetValid(e.baseSalary, e.bonus, e.deductions + amount)) return false;

        e.deductions += amount;
        return true;
    }

    public Employee findEmployee(String employeeId) {
        if (employeeId == null) return null;
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getEmployeeId().equals(employeeId)) {
                return employees[i];
            }
        }
        return null;
    }

    // ------------------------------------------------------------------
    // Package-private methods for Admin
    // ------------------------------------------------------------------

    boolean registerEmployee(Employee employee) {
        if (employee == null) {
            return false;
        }
        if (employeeCount == MAX_EMPLOYEES) {
            return false;
        }
        if (findEmployee(employee.getEmployeeId()) != null) {
            return false;
        }

        employees[employeeCount++] = employee;
        return true;
    }

    boolean removeEmployeeById(String employeeId) {
        if (employeeId == null) return false;
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getEmployeeId().equals(employeeId)) {
                for (int j = i; j < employeeCount - 1; j++) {
                    employees[j] = employees[j + 1];
                }
                employees[employeeCount - 1] = null;
                employeeCount--;
                return true;
            }
        }
        return false;
    }

    private boolean isNetValid(double base, double bonus, double deductions) {
        return base + bonus - deductions >= 0;
    }
}