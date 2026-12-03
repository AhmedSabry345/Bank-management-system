package person;

public class Admin extends Employee {

    // The manager whose employee list this admin maintains.
    private final Manager manager;

    // NOTE: adjust the super(...) call to match YOUR Employee constructor
    // (which also forwards the Person fields).
    public Admin(String employeeId, String position,
               Manager manager) {
        super(employeeId, position );
        if (manager == null) {
            throw new IllegalArgumentException("Admin needs a manager");
        }
        this.manager = manager;
    }

    // Adds a new employee. Returns false if the employee is null,
    // the id already exists, or the list is full.
    public boolean addEmployee(Employee employee)
    {
        return manager.registerEmployee(employee);
    }

    // Removes an employee by id. Returns false if the id is not found.
    public boolean removeEmployee(String employeeId)
    {
        return manager.removeEmployeeById(employeeId);
    }

}