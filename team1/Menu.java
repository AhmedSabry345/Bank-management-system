package team1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private Object bank;
    private Person currentUser;
    private String selectedRole;
    private final List<String> employees;
    private final Scanner scanner;
    private boolean running;

    public Menu() {
        this.bank = null;
        this.currentUser = null;
        this.selectedRole = null;
        this.employees = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.running = true;
    }

    public Menu(Object bank) {
        this.bank = bank;
        this.currentUser = null;
        this.selectedRole = null;
        this.employees = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.running = true;
    }

    public void showMainMenu() {
        askAdminOrEmployee();
        while (running) {
            if ("Admin".equals(selectedRole)) {
                showAdminMenu();
            } else {
                System.out.println("\n=== Employee Main Menu ===");
                System.out.println("1. Sign Up");
                System.out.println("2. Sign In");
                System.out.println("3. Switch Role (Admin / Employee)");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");

                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1":
                        handleSignUp();
                        break;
                    case "2":
                        handleSignIn();
                        break;
                    case "3":
                        askAdminOrEmployee();
                        break;
                    case "0":
                        exit();
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            }
        }
    }

    private void askAdminOrEmployee() {
        while (true) {
            System.out.println("\nAre you Admin or Employee?");
            System.out.println("1. Admin");
            System.out.println("2. Employee");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    selectedRole = "Admin";
                    return;
                case "2":
                    selectedRole = "Employee";
                    return;
                default:
                    System.out.println("Invalid choice. Please choose 1 for Admin or 2 for Employee.");
                    break;
            }
        }
    }

    public void showAdminMenu() {
        while ("Admin".equals(selectedRole) && running) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Remove Employee");
            System.out.println("3. View Employees");
            System.out.println("4. Switch Role (Admin / Employee)");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    addEmployee();
                    break;
                case "2":
                    removeEmployee();
                    break;
                case "3":
                    viewEmployees();
                    break;
                case "4":
                    askAdminOrEmployee();
                    break;
                case "0":
                    exit();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    private void addEmployee() {
        String empName = readNonEmpty("Employee name: ");
        for (String existing : employees) {
            if (existing.equalsIgnoreCase(empName)) {
                System.out.println("Employee already exists.");
                return;
            }
        }
        employees.add(empName);
        System.out.println("Employee added: " + empName);
    }

    private void removeEmployee() {
        String empName = readNonEmpty("Employee name to remove: ");
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).equalsIgnoreCase(empName)) {
                String removed = employees.remove(i);
                System.out.println("Employee removed: " + removed);
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    private void viewEmployees() {
        System.out.println("\n--- Employees List ---");
        if (employees.isEmpty()) {
            System.out.println("No employees added yet.");
            return;
        }
        for (int i = 0; i < employees.size(); i++) {
            System.out.println((i + 1) + ". " + employees.get(i));
        }
    }

    public void showCustomerMenu() {
        while (currentUser != null) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. View Profile");
            System.out.println("0. Log Out");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.println("Full Name: " + currentUser.getFullName());
                    System.out.println("Username: " + currentUser.getUsername());
                    System.out.println("Email: " + currentUser.getEmail());
                    System.out.println("Phone: " + currentUser.getPhone());
                    break;
                case "0":
                    handleLogOut();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    // ---------------------------------------------------------------
    // Employee menu: net salary + salary details (methods of Employee)
    // ---------------------------------------------------------------
    public void showEmployeeMenu() {
        if (!(currentUser instanceof Employee)) {
            System.out.println("Access denied: this menu is for employees only.");
            handleLogOut();
            return;
        }
        Employee employee = (Employee) currentUser;

        while (currentUser != null) {
            System.out.println("\n--- Employee Menu ---");
            System.out.println("1. View Profile");
            System.out.println("2. Net Salary");
            System.out.println("3. Salary Details");
            System.out.println("0. Log Out");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    employee.viewProfile();                                          // Employee.viewProfile()
                    break;
                case "2":
                    System.out.println("Net salary: " + employee.getNetSalary());   // Employee.getNetSalary()
                    break;
                case "3":
                    employee.viewSalaryDetails();                                    // Employee.viewSalaryDetails()
                    break;
                case "0":
                    handleLogOut();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    // ---------------------------------------------------------------
    // Manager menu: bonus / deductions / update salary (methods of Manager)
    // ---------------------------------------------------------------
    public void showManagerMenu() {
        if (!(currentUser instanceof Manager)) {
            System.out.println("Access denied: this menu is for managers only.");
            handleLogOut();
            return;
        }
        Manager manager = (Manager) currentUser;

        while (currentUser != null) {
            System.out.println("\n--- Manager Menu ---");
            System.out.println("1. View Profile");
            System.out.println("2. Add Bonus");
            System.out.println("3. Add Deductions");
            System.out.println("4. Update Salary");
            System.out.println("0. Log Out");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.println("Full Name: " + currentUser.getFullName());
                    System.out.println("Username: " + currentUser.getUsername());
                    break;
                case "2":
                    handleAddBonus(manager);
                    break;
                case "3":
                    handleAddDeduction(manager);
                    break;
                case "4":
                    handleUpdateSalary(manager);
                    break;
                case "0":
                    handleLogOut();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    private void handleAddBonus(Manager manager) {
        String id = readNonEmpty("Employee id: ");
        double amount = readDouble("Bonus amount: ");

        if (manager.addBonus(id, amount)) {                       // Manager.addBonus(String, double)
            System.out.println("Bonus added successfully.");
            showSalaryOf(manager, id);
        } else {
            System.out.println("Failed: employee not found in your list, or invalid amount.");
        }
    }

    private void handleAddDeduction(Person.Manager manager) {
        String id = readNonEmpty("Employee id: ");
        double amount = readDouble("Deduction amount: ");

        if (manager.addDeduction(id, amount)) {                   // Manager.addDeduction(String, double)
            System.out.println("Deduction added successfully.");
            showSalaryOf(manager, id);
        } else {
            System.out.println("Failed: employee not found in your list, invalid amount, or deduction exceeds the salary.");
        }
    }

    private void handleUpdateSalary(Manager manager) {
        String id = readNonEmpty("Employee id: ");
        double newSalary = readDouble("New base salary: ");

        if (manager.updateSalary(id, newSalary)) {                // Manager.updateSalary(String, double)
            System.out.println("Salary updated successfully.");
            showSalaryOf(manager, id);
        } else {
            System.out.println("Failed: employee not found in your list, invalid salary, or net salary would be negative.");
        }
    }

    // Confirms the change by showing the employee's salary after the operation.
    private void showSalaryOf(Manager manager, String employeeId) {
        Employee e = manager.findEmployee(employeeId);            // Manager.findEmployee(String)
        if (e != null) {
            e.viewSalaryDetails();                                // Employee.viewSalaryDetails()
        }
    }

    public void handleSignUp() {
        System.out.println("\n--- Sign Up ---");
        String personId = readNonEmpty("Person ID: ");
        String firstName = readNonEmpty("First Name: ");
        String lastName = readNonEmpty("Last Name: ");
        String nationalId = readNonEmpty("National ID: ");
        String phone = readNonEmpty("Phone: ");
        String email = readNonEmpty("Email: ");
        String username = readNonEmpty("Username: ");
        String password = readNonEmpty("Password: ");

        try {
            Customer customer = new Customer(
                    personId, firstName, lastName, nationalId,
                    phone, email, username, password
            );
            if (customer.signUp()) {
                System.out.println("Sign up successful.");
            } else {
                System.out.println("Sign up rejected: username already exists.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Sign up rejected: " + e.getMessage());
        }
    }

    public void handleSignIn() {
        System.out.println("\n--- Sign In ---");
        String username = readNonEmpty("Username: ");
        String password = readNonEmpty("Password: ");

        if (Person.signIn(username, password)) {
            currentUser = Person.getCurrentUser();
            System.out.println("Welcome, " + currentUser.getFullName());
            routeToRoleMenu(currentUser);
        } else {
            System.out.println("Sign in failed: invalid username or password.");
        }
    }

    // CHANGED: the old shortcut  if ("Employee".equals(selectedRole)) { showEmployeeMenu(); return; }
    // sent EVERY user (even a Manager) to the employee menu, so the manager menu was unreachable.
    // Manager and Admin extend Employee, so the most specific class is checked first.
    private void routeToRoleMenu(Person user) {
        if (user instanceof Person.Manager) {
            showManagerMenu();
        } else if (user instanceof Person.Employee) {
            showEmployeeMenu();
        } else {
            showCustomerMenu();
        }
    }

    public void handleLogOut() {
        if (currentUser != null) {
            currentUser.logOut();
            currentUser = null;
        }
        System.out.println("Logged out. Returning to sign in menu.");
    }

    public void exit() {
        if (currentUser != null) {
            currentUser.logOut();
            currentUser = null;
        }
        running = false;
        System.out.println("Exiting application.");
    }

    private String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please enter a value.");
        }
    }

    // Reads a number; asks again if the text is not a valid number.
    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}