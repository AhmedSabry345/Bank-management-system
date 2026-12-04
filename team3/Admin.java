package team3;

import java.util.Date;

public class Admin extends Employee {

    // The manager whose employee list this admin maintains.
    private final Manager manager;

    // Constructor متطابق مع كلاس Employee + خاصية manager
    public Admin(String firstName, String lastName,
                 String nationalId, String phone, String email,
                 String username, String password,
                 String position, String branchId,
                 double baseSalary, Date hireDate,
                 Manager manager) {

        super(firstName, lastName, nationalId, phone, email,
                username, password, position, branchId, baseSalary, hireDate);

        if (manager == null) {
            throw new IllegalArgumentException("Admin needs a manager");
        }
        this.manager = manager;
    }

    public Manager getManager() {
        return manager;
    }

    // Adds a new employee. Returns false if the employee is null,
    // the id already exists, or the list is full.
    public boolean addEmployee(Employee employee) {
        return manager.registerEmployee(employee);
    }

    // Removes an employee by id. Returns false if the id is not found.
    public boolean removeEmployee(String employeeId) {
        return manager.removeEmployeeById(employeeId);
    }
}