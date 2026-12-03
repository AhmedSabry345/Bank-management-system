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

    public void showEmployeeMenu() {
        while (currentUser != null) {
            System.out.println("\n--- Employee Menu ---");
            System.out.println("1. View Profile");
            System.out.println("0. Log Out");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.println("Full Name: " + currentUser.getFullName());
                    System.out.println("Username: " + currentUser.getUsername());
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

    public void showManagerMenu() {
        while (currentUser != null) {
            System.out.println("\n--- Manager Menu ---");
            System.out.println("1. View Profile");
            System.out.println("0. Log Out");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.println("Full Name: " + currentUser.getFullName());
                    System.out.println("Username: " + currentUser.getUsername());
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

    private void routeToRoleMenu(Person user) {
        if ("Employee".equals(selectedRole)) {
            showEmployeeMenu();
            return;
        }
        String role = user.getClass().getSimpleName();
        switch (role) {
            case "Customer":
                showCustomerMenu();
                break;
            case "Employee":
                showEmployeeMenu();
                break;
            case "Manager":
                showManagerMenu();
                break;
            default:
                showCustomerMenu();
                break;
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
}