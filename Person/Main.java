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


        admin.addEmployee(emp);
      manager.updateSalary("E1",5000);
       double Net_salary= emp.get_netsalary();
        System.out.println("Net salary: " + Net_salary);
        System.out.println("====================================================");

        manager.addBonus("E1",1500);
        manager.addDeduction("E1",3000);
       Net_salary= emp.get_netsalary();
        System.out.println("Net salary: " + Net_salary);
        System.out.println("====================================================");
        emp.view_salary_details();


    }
}