package team3;

public class Manager extends team3.Employee {

    private static final int MAX_EMPLOYEES = 50;

    private final double approvalLimit;
    private final team3.Employee[] employees = new team3.Employee[MAX_EMPLOYEES];
    private int employeeCount = 0;

    // NOTE: adjust the super(...) call to match YOUR Employee constructor
    // (which also forwards the Person fields).
    public Manager(String employeeId, String position,
                   double approvalLimit) {
        super(employeeId, position);
        this.approvalLimit = approvalLimit;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    // ------------------------------------------------------------------
    // Salary operations (public: called from Menu)
    // Each one only validates and updates, and returns true/false.
    // Messages are printed by Menu, not here.
    // ------------------------------------------------------------------

    // Replaces the base salary of an employee with a new value.
    public boolean updateSalary(String employeeId, double newSalary) {
        team3.Employee e = findEmployee(employeeId);
        if (e == null || newSalary <= 0) return false;
        if (!isNetValid(newSalary, e.bonus, e.deductions)) return false;

        e.baseSalary = newSalary;
        return true;
    }

    // Sets the bonus of the current month (replaces the old value).
    public boolean addBonus(String employeeId, double amount) {
        team3.Employee e = findEmployee(employeeId);
        if (e == null || amount <= 0) return false;

        e.bonus += amount;
        return true;
    }

    // Sets the deductions of the current month (replaces the old value).
    // Rejected if the net salary would become negative.
    public boolean addDeduction(String employeeId, double amount) {
        Employee e = findEmployee(employeeId);
        if (e == null || amount <= 0) return false;
        if (!isNetValid(e.baseSalary, e.bonus, e.deductions + amount)) return false;

        e.deductions += amount;
        return true;
    }

    // Public so Menu can show the employee salary details after an update.
    // Returns null if the employee is not in this manager's list.
    //ممكن  نعمل binary search
    public Employee findEmployee(String employeeId) {
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getEmployee_Id().equals(employeeId)) {
                return employees[i];
            }
        }
        return null;
    }

    // ------------------------------------------------------------------
    // Package-private (no "public"): only Admin, which is in the same
    // package, can add or remove employees from this manager's list.
    // ------------------------------------------------------------------

    boolean registerEmployee(Employee employee) {
        if (employee == null)
        {
            return false;
        }
        if (employeeCount == MAX_EMPLOYEES) {
            return false;

        }
        if (findEmployee(employee.getEmployee_Id()) != null) {
            return false; // no duplicate id
        }

        employees[employeeCount++] = employee;
        return true;
    }

    boolean removeEmployeeById(String employeeId) {
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getEmployee_Id().equals(employeeId)) {
                for (int j = i; j < employeeCount - 1; j++) {
                    employees[j] = employees[j + 1];     // كل واحد ياخد مكان اللي بعده
                }
                employees[employeeCount - 1] = null;     // نمسح الخانة الأخيرة المكررة
                employeeCount--;
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------

    // Rule: the net salary must never be negative.
    private boolean isNetValid(double base, double bonus, double deductions)
    {
        return base + bonus - deductions >= 0;
    }
}