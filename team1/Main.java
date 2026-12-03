package Person;

import java.util.Locale;

// Prints the REAL values after every operation so you can watch what happens.
// Run it with the green arrow next to main() in IntelliJ.
//
// Written for the team's constructors:
//   Employee(id, position)   Manager(id, position, approvalLimit)   Admin(id, position, manager)
// Employees are created WITHOUT a salary; the manager sets it with updateSalary().
// This class reads the protected salary fields directly (it is in package Person),
// so it does not depend on viewSalaryDetails() or on the name of the id getter.

public class Main {

    // Locale.US so the numbers print the same on every computer (no Arabic digits / commas)
    private static void show(String title, Employee e) {
        System.out.println(String.format(Locale.US,
                "   %-26s base=%7.2f  bonus=%7.2f  deductions=%7.2f  NET=%7.2f",
                title, e.baseSalary, e.bonus, e.deductions, e.baseSalary + e.bonus - e.deductions));    }

    private static void step(String action, boolean result) {
        System.out.println(">> " + action + "  ->  " + (result ? "OK" : "REJECTED"));
    }

    public static void main(String[] args) {
        Manager manager = new Manager("M1", "Branch manager", 5000);
        Admin admin = new Admin("A1", "System admin", manager);
        Employee emp = new Employee("E1", "Teller");   // no salary yet

        System.out.println("===== the manager sets the first salary =====");
        step("admin.addEmployee(E1)", admin.addEmployee(emp));
        show("start (no salary yet)", emp);

        step("addDeduction(E1, 50)", manager.addDeduction("E1", 50));
        show("deduction before salary", emp);

        step("updateSalary(E1, 500)", manager.updateSalary("E1", 500));
        show("first salary 500", emp);

        System.out.println();
        System.out.println("===== salary operations on one employee =====");
        step("updateSalary(E1, 200)", manager.updateSalary("E1", 200));
        show("salary 500 -> 200", emp);

        step("addBonus(E1, 100)", manager.addBonus("E1", 100));
        show("after bonus 100", emp);

        step("addDeduction(E1, 50)", manager.addDeduction("E1", 50));
        show("after deduction 50", emp);

        System.out.println();
        System.out.println("===== invalid operations (nothing should change) =====");
        step("addDeduction(E1, 1000)", manager.addDeduction("E1", 1000));
        show("deduction too big", emp);

        step("updateSalary(E1, 0)", manager.updateSalary("E1", 0));
        show("salary 0", emp);

        step("addBonus(E1, -20)", manager.addBonus("E1", -20));
        show("negative bonus", emp);

        step("updateSalary(X, 300)", manager.updateSalary("X", 300));
        show("unknown id", emp);

        System.out.println();
        System.out.println("===== boundary: net salary exactly 0 is allowed =====");
        step("addDeduction(E1, 300)", manager.addDeduction("E1", 300));
        show("deduction 300", emp);

        step("updateSalary(E1, 100)", manager.updateSalary("E1", 100));
        show("salary 100 would make net < 0", emp);

        System.out.println();
        System.out.println("===== admin: add and remove =====");
        Employee e2 = new Employee("E2", "Clerk");
        Employee e3 = new Employee("E3", "Clerk");
        step("admin.addEmployee(E2)", admin.addEmployee(e2));
        step("admin.addEmployee(E3)", admin.addEmployee(e3));
        step("admin.addEmployee(E2) again", admin.addEmployee(e2));

        step("admin.removeEmployee(E2)", admin.removeEmployee("E2"));
        System.out.println("   E1 still found: " + (manager.findEmployee("E1") != null));
        System.out.println("   E2 still found: " + (manager.findEmployee("E2") != null));
        System.out.println("   E3 still found: " + (manager.findEmployee("E3") != null));

        step("addBonus(E2, 50) after removal", manager.addBonus("E2", 50));
        step("admin.removeEmployee(E2) again", admin.removeEmployee("E2"));
    }
}