package team3;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private Bank bank;
    private Person currentUser;
    private String selectedRole;
    private final Scanner scanner;
    private boolean running;

    public Menu() {
        this.bank = new Bank("NBE - National Bank");
        this.currentUser = null;
        this.selectedRole = null;
        this.scanner = new Scanner(System.in);
        this.running = true;
        initTestUsers();
    }

    public Menu(Bank bank) {
        this.bank = (bank != null) ? bank : new Bank("NBE - National Bank");
        this.currentUser = null;
        this.selectedRole = null;
        this.scanner = new Scanner(System.in);
        this.running = true;
        initTestUsers();
    }

    private void initTestUsers() {
        // Manager -> P-101, E-101
        Manager testManager = new Manager(
                "Ahmed", "Magdy", "30101010101010",
                "01000000000", "manager@bank.com", "manager1", "Pass@1234",
                "Branch Manager", "BR-01", 20000.0, new Date(), 5000.0
        );
        bank.registerEmployee(testManager);

        // Admin -> P-102, E-102
        Admin testAdmin = new Admin(
                "Sara", "Adel", "30303030303030",
                "01222222222", "admin@bank.com", "admin1", "Pass@1234",
                "System Admin", "BR-01", 12000.0, new Date(), testManager
        );
        bank.registerEmployee(testAdmin);

        // Employee -> P-103, E-103
        Employee testEmp = new Employee(
                "Ali", "Hassan", "30202020202020",
                "01111111111", "ali@bank.com", "emp1", "Pass@1234",
                "Teller", "BR-01", 8000.0, new Date()
        );
        bank.registerEmployee(testEmp);
        testManager.registerEmployee(testEmp);

        // Customer 1 -> P-104 | Account -> ACC-1001
        Customer c1 = new Customer(
                "Omar", "Khaled", "30404040404040",
                "01011111111", "omar@mail.com", "omar1", "Pass@1234"
        );
        bank.registerCustomer(c1, "omar1");
        Account a1 = c1.openAccount("EGP", 5000.0);
        bank.registerAccount(a1);

        // Customer 2 -> P-105 | Account -> ACC-1002
        Customer c2 = new Customer(
                "Mona", "Sami", "30505050505050",
                "01022222222", "mona@mail.com", "mona1", "Pass@1234"
        );
        bank.registerCustomer(c2, "mona1");
        Account a2 = c2.openAccount("EGP", 2000.0);
        bank.registerAccount(a2);
    }

    public void showMainMenu() {
        askRole();
        while (running) {
            System.out.println("\n=== " + selectedRole + " Main Menu ===");
            if ("Customer".equals(selectedRole)) {
                System.out.println("1. Sign Up");
                System.out.println("2. Sign In");
                System.out.println("3. Switch Role (Admin / Manager / Employee / Customer)");
                System.out.println("0. Exit");
            } else {
                System.out.println("1. Sign In");
                System.out.println("2. Switch Role (Admin / Manager / Employee / Customer)");
                System.out.println("0. Exit");
            }
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            if ("Customer".equals(selectedRole)) {
                switch (choice) {
                    case "1": handleSignUp(); break;
                    case "2": handleSignIn(); break;
                    case "3": askRole(); break;
                    case "0": exit(); break;
                    default: System.out.println("Invalid choice. Please try again.");
                }
            } else {
                switch (choice) {
                    case "1": handleSignIn(); break;
                    case "2": askRole(); break;
                    case "0": exit(); break;
                    default: System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }

    private void askRole() {
        while (true) {
            System.out.println("\nSelect Your Role:");
            System.out.println("1. Admin");
            System.out.println("2. Manager");
            System.out.println("3. Employee");
            System.out.println("4. Customer");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": selectedRole = "Admin"; return;
                case "2": selectedRole = "Manager"; return;
                case "3": selectedRole = "Employee"; return;
                case "4": selectedRole = "Customer"; return;
                default: System.out.println("Invalid choice. Please choose 1, 2, 3, or 4.");
            }
        }
    }

    // =========================================================================
    // 1. ADMIN MENU
    // =========================================================================
    public void showAdminMenu(Admin admin) {
        while ("Admin".equals(selectedRole) && running && currentUser != null) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. View Profile & Net Salary");
            System.out.println("2. Add Employee");
            System.out.println("3. Remove Employee");
            System.out.println("4. View All Bank Employees");
            System.out.println("0. Log Out");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    admin.viewProfile();
                    admin.view_salary_details();
                    break;
                case "2":
                    handleAdminAddEmployee(admin);
                    break;
                case "3":
                    handleAdminRemoveEmployee(admin);
                    break;
                case "4":
                    viewEmployeeCards(bank.getEmployees(), "Bank Employees");
                    break;
                case "0":
                    handleLogOut();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void handleAdminAddEmployee(Admin admin) {
        System.out.println("\n--- Add New Employee ---");
        String firstName = readNonEmpty("First Name: ");
        String lastName = readNonEmpty("Last Name: ");
        String nationalId = readNonEmpty("National ID: ");
        String phone = readNonEmpty("Phone: ");
        String email = readValidEmail("Email: ");
        String username = readUniqueUsername("Username: ");
        String password = readNonEmpty("Password: ");
        String position = readNonEmpty("Position: ");
        String branchId = readNonEmpty("Branch ID: ");
        double baseSalary = readNonNegativeDouble("Base Salary: ");

        try {
            Employee newEmp = new Employee(
                    firstName, lastName, nationalId,
                    phone, email, username, password,
                    position, branchId, baseSalary, new Date()
            );
            if (admin.addEmployee(newEmp)) {
                bank.registerEmployee(newEmp);
                System.out.println("Employee added and registered successfully!");
                System.out.println("Generated Person ID   : " + newEmp.getPersonId());
                System.out.println("Generated Employee ID : " + newEmp.getEmployeeId());
            } else {
                System.out.println("Failed: Manager employee list is full.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void handleAdminRemoveEmployee(Admin admin) {
        String empId = readNonEmpty("Employee ID to remove: ");
        boolean removedFromManager = admin.removeEmployee(empId);
        boolean removedFromBank = bank.removeEmployee(empId);

        if (removedFromManager || removedFromBank) {
            System.out.println("Employee [" + empId + "] removed completely from the system.");
        } else {
            System.out.println("Employee ID not found.");
        }
    }

    private void viewEmployeeCards(List<Employee> list, String title) {
        System.out.println("\n============================================= " + title + " =============================================");
        if (list.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        int perRow = 3;
        for (int i = 0; i < list.size(); i += perRow) {
            int end = Math.min(i + perRow, list.size());

            for (int j = i; j < end; j++) {
                String sep = (j < end - 1) ? " | " : "";
                System.out.printf("%-32s%s", "ID       : " + list.get(j).getEmployeeId(), sep);
            }
            System.out.println();

            for (int j = i; j < end; j++) {
                String sep = (j < end - 1) ? " | " : "";
                System.out.printf("%-32s%s", "Name     : " + list.get(j).getFullName(), sep);
            }
            System.out.println();

            for (int j = i; j < end; j++) {
                String sep = (j < end - 1) ? " | " : "";
                System.out.printf("%-32s%s", "Position : " + list.get(j).getPosition(), sep);
            }
            System.out.println();

            for (int j = i; j < end; j++) {
                String sep = (j < end - 1) ? " | " : "";
                System.out.printf("%-32s%s", "Net Sal. : " + list.get(j).getNetSalary(), sep);
            }
            System.out.println();

            System.out.println("----------------------------------------------------------------------------------------------------------");
        }
    }

    // =========================================================================
    // 2. MANAGER MENU
    // =========================================================================
    public void showManagerMenu(Manager man1) {
        while ("Manager".equals(selectedRole) && running && currentUser != null) {
            System.out.println("\n--- Manager Menu (Approval Limit: " + man1.getApprovalLimit() + ") ---");
            System.out.println("1. View Profile");
            System.out.println("2. View My Salary Details & Net Salary");
            System.out.println("3. View My Team");
            System.out.println("4. Add Bonus to Employee");
            System.out.println("5. Add Deductions to Employee");
            System.out.println("6. Update Employee Salary");
            System.out.println("7. Find Employee & View Salary");
            System.out.println("0. Log Out");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    man1.viewProfile();
                    break;
                case "2":
                    man1.view_salary_details();
                    break;
                case "3":
                    viewEmployeeCards(Arrays.asList(man1.getTeam()), "Manager Team");
                    break;
                case "4":
                    handleAddBonus(man1);
                    break;
                case "5":
                    handleAddDeduction(man1);
                    break;
                case "6":
                    handleUpdateSalary(man1);
                    break;
                case "7":
                    String id = readNonEmpty("Employee ID: ");
                    showSalaryOf(man1, id);
                    break;
                case "0":
                    handleLogOut();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // =========================================================================
    // 3. EMPLOYEE MENU
    // =========================================================================
    public void showEmployeeMenu(Employee emp) {
        while ("Employee".equals(selectedRole) && running && currentUser != null) {
            System.out.println("\n--- Employee Menu ---");
            System.out.println("1. View Profile");
            System.out.println("2. View Salary Details & Net Salary");
            System.out.println("3. View All Customers");
            System.out.println("4. Find Customer by ID");
            System.out.println("5. Find Account & Manage Status (Freeze / Unfreeze)");
            System.out.println("0. Log Out");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    emp.viewProfile();
                    break;
                case "2":
                    emp.view_salary_details();
                    break;
                case "3":
                    viewAllCustomers();
                    break;
                case "4":
                    handleFindCustomer();
                    break;
                case "5":
                    handleManageAccountStatus();
                    break;
                case "0":
                    handleLogOut();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void viewAllCustomers() {
        System.out.println("\n============================================= Bank Customers =============================================");
        List<Customer> list = bank.getCustomers();
        if (list.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }

        int perRow = 3;
        for (int i = 0; i < list.size(); i += perRow) {
            int end = Math.min(i + perRow, list.size());

            for (int j = i; j < end; j++) {
                String sep = (j < end - 1) ? " | " : "";
                System.out.printf("%-32s%s", "ID       : " + list.get(j).getPersonId(), sep);
            }
            System.out.println();

            for (int j = i; j < end; j++) {
                String sep = (j < end - 1) ? " | " : "";
                System.out.printf("%-32s%s", "Name     : " + list.get(j).getFullName(), sep);
            }
            System.out.println();

            for (int j = i; j < end; j++) {
                String sep = (j < end - 1) ? " | " : "";
                System.out.printf("%-32s%s", "Accounts : " + list.get(j).getAccountObjects().size(), sep);
            }
            System.out.println();

            for (int j = i; j < end; j++) {
                String sep = (j < end - 1) ? " | " : "";
                System.out.printf("%-32s%s", "Total    : " + list.get(j).getTotalBalance(), sep);
            }
            System.out.println();

            System.out.println("----------------------------------------------------------------------------------------------------------");
        }
    }

    private void handleFindCustomer() {
        String custId = readNonEmpty("Enter Customer ID: ");
        Customer c = bank.findCustomerById(custId);
        if (c != null) {
            System.out.println("Customer Found: " + c.getFullName()
                    + " | Username: " + c.getUsername()
                    + " | Phone: " + c.getPhone()
                    + " | Total Balance: " + c.getTotalBalance());
        }
    }

    private void handleManageAccountStatus() {
        String accNum = readNonEmpty("Enter Account Number: ");
        Account acc = bank.findAccount(accNum);
        if (acc == null) return;

        System.out.println("\n----- Account Info -----");
        System.out.println("Account Number : " + acc.getAccountNumber());
        System.out.println("Owner ID       : " + acc.getOwnerId());
        System.out.println("Balance        : " + acc.getBalance() + " " + acc.getCurrency());
        System.out.println("Status         : " + acc.getStatus());
        System.out.println("------------------------");

        System.out.println("1. Freeze Account");
        System.out.println("2. Unfreeze Account");
        System.out.println("0. Back");
        System.out.print("Choose an option: ");
        String sub = scanner.nextLine().trim();

        try {
            if ("1".equals(sub)) {
                acc.freeze();
                System.out.println("Account frozen successfully.");
            } else if ("2".equals(sub)) {
                acc.unfreeze();
                System.out.println("Account unfrozen successfully.");
            }
        } catch (RuntimeException e) {
            System.out.println("Operation failed: " + e.getMessage());
        }
    }

    // =========================================================================
    // 4. CUSTOMER MENU
    // =========================================================================
    public void showCustomerMenu(Customer customer) {
        while ("Customer".equals(selectedRole) && running && currentUser != null) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. View Profile");
            System.out.println("2. Open New Account");
            System.out.println("3. View My Accounts & Total Balance");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Transfer Money");
            System.out.println("7. Close Account");
            System.out.println("8. Update Profile");
            System.out.println("9. Change Password");
            System.out.println("0. Log Out");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.println("----- Customer Profile -----");
                    System.out.println("Customer ID : " + customer.getPersonId());
                    System.out.println("Full Name   : " + customer.getFullName());
                    System.out.println("Username    : " + customer.getUsername());
                    System.out.println("Email       : " + customer.getEmail());
                    System.out.println("Phone       : " + customer.getPhone());
                    System.out.println("Status      : " + customer.getStatus());
                    System.out.println("Joined Date : " + customer.getRegistrationDate());
                    break;
                case "2":
                    handleOpenAccount(customer);
                    break;
                case "3":
                    handleViewAccounts(customer);
                    break;
                case "4":
                    handleDeposit(customer);
                    break;
                case "5":
                    handleWithdraw(customer);
                    break;
                case "6":
                    handleTransfer(customer);
                    break;
                case "7":
                    handleCloseAccount(customer);
                    break;
                case "8":
                    handleUpdateCustomerProfile(customer);
                    break;
                case "9":
                    handleChangePassword(customer);
                    break;
                case "0":
                    handleLogOut();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void handleUpdateCustomerProfile(Customer customer) {
        String firstName = readNonEmpty("New First Name: ");
        String lastName = readNonEmpty("New Last Name: ");
        String email = readValidEmail("New Email: ");
        try {
            if (customer.updateProfile(firstName, lastName, email)) {
                System.out.println("Profile updated successfully.");
            } else {
                System.out.println("Failed to update profile.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void handleChangePassword(Person user) {
        String oldPass = readNonEmpty("Current Password: ");
        String newPass = readNonEmpty("New Password: ");
        try {
            if (user.changePassword(oldPass, newPass)) {
                System.out.println("Password changed successfully.");
            } else {
                System.out.println("Failed: Current password is incorrect.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void handleOpenAccount(Customer customer) {
        String currency = readNonEmpty("Currency (e.g., EGP, USD): ");
        double initialDeposit = readNonNegativeDouble("Initial Deposit: ");
        try {
            Account acc = customer.openAccount(currency, initialDeposit);
            bank.registerAccount(acc);
            System.out.println("Account opened successfully! Account Number: " + acc.getAccountNumber());
        } catch (RuntimeException e) {
            System.out.println("Failed to open account: " + e.getMessage());
        }
    }

    private void handleViewAccounts(Customer customer) {
        List<Account> accounts = customer.getAccountObjects();
        if (accounts.isEmpty()) {
            System.out.println("You have no accounts yet.");
            return;
        }

        System.out.println("\n============================================= My Accounts ==============================================");
        int perRow = 3;

        for (int i = 0; i < accounts.size(); i += perRow) {
            int end = Math.min(i + perRow, accounts.size());

            for (int j = i; j < end; j++) {
                String sep = (j < end - 1) ? " | " : "";
                System.out.printf("%-32s%s", "Account " + (j + 1), sep);
            }
            System.out.println();

            for (int j = i; j < end; j++) {
                String sep = (j < end - 1) ? " | " : "";
                System.out.printf("%-32s%s", "Number  : " + accounts.get(j).getAccountNumber(), sep);
            }
            System.out.println();

            for (int j = i; j < end; j++) {
                String sep = (j < end - 1) ? " | " : "";
                String balText = accounts.get(j).getBalance() + " " + accounts.get(j).getCurrency();
                System.out.printf("%-32s%s", "Balance : " + balText, sep);
            }
            System.out.println();

            for (int j = i; j < end; j++) {
                String sep = (j < end - 1) ? " | " : "";
                System.out.printf("%-32s%s", "Status  : " + accounts.get(j).getStatus(), sep);
            }
            System.out.println();

            System.out.println("----------------------------------------------------------------------------------------------------------");
        }

        System.out.println("Total Balance: " + customer.getTotalBalance());
    }

    private void handleDeposit(Customer customer) {
        String accNum = readNonEmpty("Enter Your Account Number: ");
        Account acc = customer.findAccount(accNum);
        if (acc == null) {
            System.out.println("Deposit failed: Account [" + accNum + "] not found in your accounts.");
            return;
        }
        if (acc.getStatus() != Account.AccountStatus.ACTIVE) {
            System.out.println("Deposit failed: Account is " + acc.getStatus() + ".");
            return;
        }

        double amount = readPositiveDouble("Enter Deposit Amount: ");
        try {
            customer.deposit(accNum, amount);
            System.out.println("Deposit successful! New Balance: " + acc.getBalance());
        } catch (RuntimeException e) {
            System.out.println("Deposit failed: " + e.getMessage());
        }
    }

    private void handleWithdraw(Customer customer) {
        String accNum = readNonEmpty("Enter Your Account Number: ");
        Account acc = customer.findAccount(accNum);
        if (acc == null) {
            System.out.println("Withdrawal failed: Account [" + accNum + "] not found in your accounts.");
            return;
        }
        if (acc.getStatus() != Account.AccountStatus.ACTIVE) {
            System.out.println("Withdrawal failed: Account is " + acc.getStatus() + ".");
            return;
        }

        double amount = readPositiveDouble("Enter Withdrawal Amount: ");
        try {
            customer.withdraw(accNum, amount);
            System.out.println("Withdrawal successful! New Balance: " + acc.getBalance());
        } catch (RuntimeException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }
    }

    private void handleTransfer(Customer customer) {
        String fromAccNum = readNonEmpty("From Your Account Number: ");
        Account fromAcc = customer.findAccount(fromAccNum);
        if (fromAcc == null) {
            System.out.println("Transfer failed: Source account [" + fromAccNum + "] not found in your accounts.");
            return;
        }
        if (fromAcc.getStatus() != Account.AccountStatus.ACTIVE) {
            System.out.println("Transfer failed: Source account is " + fromAcc.getStatus() + ".");
            return;
        }

        String toAccNum = readNonEmpty("To Destination Account Number: ");
        if (toAccNum.equalsIgnoreCase(fromAccNum)) {
            System.out.println("Transfer failed: Cannot transfer to the same account.");
            return;
        }
        Account toAcc = bank.findAccount(toAccNum);
        if (toAcc == null) {
            return;
        }
        if (toAcc.getStatus() != Account.AccountStatus.ACTIVE) {
            System.out.println("Transfer failed: Destination account is " + toAcc.getStatus() + ".");
            return;
        }

        double amount = readPositiveDouble("Transfer Amount: ");
        try {
            fromAcc.transfer(toAcc, amount);
            System.out.println("Transfer successful! Your New Balance: " + fromAcc.getBalance());
        } catch (RuntimeException e) {
            System.out.println("Transfer failed: " + e.getMessage());
        }
    }

    private void handleCloseAccount(Customer customer) {
        String accNum = readNonEmpty("Enter Account Number to Close: ");
        Account acc = customer.findAccount(accNum);
        if (acc == null) {
            System.out.println("Failed to close account: Account [" + accNum + "] not found in your accounts.");
            return;
        }
        try {
            customer.closeAccount(accNum);
            System.out.println("Account closed successfully.");
        } catch (RuntimeException e) {
            System.out.println("Failed to close account: " + e.getMessage());
        }
    }

    // =========================================================================
    // AUTHENTICATION & ROUTING
    // =========================================================================
    public void handleSignUp() {
        System.out.println("\n--- Customer Sign Up ---");
        String firstName = readNonEmpty("First Name: ");
        String lastName = readNonEmpty("Last Name: ");
        String nationalId = readNonEmpty("National ID: ");
        String phone = readNonEmpty("Phone: ");
        String email = readValidEmail("Email: ");
        String username = readUniqueUsername("Username: ");
        String password = readNonEmpty("Password: ");

        try {
            Customer customer = new Customer(
                    firstName, lastName, nationalId,
                    phone, email, username, password
            );
            if (bank.registerCustomer(customer, username)) {
                System.out.println("Your Customer ID is: " + customer.getPersonId());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Sign up rejected: " + e.getMessage());
        }
    }

    public void handleSignIn() {
        System.out.println("\n--- Sign In ---");
        String username = readNonEmpty("Username: ");
        String password = readNonEmpty("Password: ");

        Person authenticatedUser = bank.authenticate(username, password);
        if (authenticatedUser != null) {
            routeToRoleMenu(authenticatedUser);
        }
    }

    private void routeToRoleMenu(Person user) {
        if ("Admin".equals(selectedRole)) {
            if (user instanceof Admin) {
                currentUser = user;
                System.out.println("Login successful! Welcome Admin: " + user.getFullName());
                showAdminMenu((Admin) user);
            } else {
                System.out.println("Access denied: This account is not an admin account.");
            }
            return;
        }

        if ("Manager".equals(selectedRole)) {
            if (user instanceof Manager) {
                currentUser = user;
                System.out.println("Login successful! Welcome Manager: " + user.getFullName());
                showManagerMenu((Manager) user);
            } else {
                System.out.println("Access denied: This account is not a manager account.");
            }
            return;
        }

        if ("Employee".equals(selectedRole)) {
            if (user instanceof Employee && !(user instanceof Manager) && !(user instanceof Admin)) {
                currentUser = user;
                System.out.println("Login successful! Welcome Employee: " + user.getFullName());
                showEmployeeMenu((Employee) user);
            } else {
                System.out.println("Access denied: This account is not an employee account.");
            }
            return;
        }

        if ("Customer".equals(selectedRole)) {
            if (user instanceof Customer) {
                currentUser = user;
                System.out.println("Login successful! Welcome Customer: " + user.getFullName());
                showCustomerMenu((Customer) user);
            } else {
                System.out.println("Access denied: This account is not a customer account.");
            }
        }
    }

    // =========================================================================
    // MANAGER SALARY HELPERS
    // =========================================================================
    private void handleAddBonus(Manager manager) {
        String id = readNonEmpty("Employee ID: ");
        Employee e = manager.findEmployee(id);
        if (e == null) {
            System.out.println("Failed: Employee [" + id + "] not found in your team.");
            return;
        }

        double amount = readPositiveDouble("Bonus amount: ");
        if (manager.addBonus(id, amount)) {
            System.out.println("Bonus added successfully.");
            e.view_salary_details();
        } else {
            System.out.println("Failed: Bonus exceeds approval limit (" + manager.getApprovalLimit() + ").");
        }
    }

    private void handleAddDeduction(Manager manager) {
        String id = readNonEmpty("Employee ID: ");
        Employee e = manager.findEmployee(id);
        if (e == null) {
            System.out.println("Failed: Employee [" + id + "] not found in your team.");
            return;
        }

        double amount = readPositiveDouble("Deduction amount: ");
        if (manager.addDeduction(id, amount)) {
            System.out.println("Deduction added successfully.");
            e.view_salary_details();
        } else {
            System.out.println("Failed: Deduction exceeds the net salary.");
        }
    }

    private void handleUpdateSalary(Manager manager) {
        String id = readNonEmpty("Employee ID: ");
        Employee e = manager.findEmployee(id);
        if (e == null) {
            System.out.println("Failed: Employee [" + id + "] not found in your team.");
            return;
        }

        double newSalary = readPositiveDouble("New base salary: ");
        if (manager.updateSalary(id, newSalary)) {
            System.out.println("Salary updated successfully.");
            e.view_salary_details();
        } else if ((newSalary - e.getBaseSalary()) > manager.getApprovalLimit()) {
            System.out.println("Failed: Salary raise exceeds approval limit (" + manager.getApprovalLimit() + ").");
        } else {
            System.out.println("Failed: New base salary (" + newSalary + ") + bonus (" + e.getBonus()
                    + ") cannot be less than existing deductions (" + e.getDeductions() + ").");
        }
    }

    private void showSalaryOf(Manager manager, String employeeId) {
        Employee e = manager.findEmployee(employeeId);
        if (e != null) {
            e.view_salary_details();
        } else {
            System.out.println("Employee not found in your list.");
        }
    }

    // =========================================================================
    // LOGOUT, EXIT & INPUT HELPERS (Instant Validation)
    // =========================================================================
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

    private String readValidEmail(String prompt) {
        while (true) {
            String email = readNonEmpty(prompt);
            int atIndex = email.indexOf('@');
            int dotIndex = email.lastIndexOf('.');
            if (atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < email.length() - 1) {
                return email;
            }
            System.out.println("Invalid email format (must contain '@' and a domain like name@mail.com). Please try again.");
        }
    }

    private String readUniqueUsername(String prompt) {
        while (true) {
            String username = readNonEmpty(prompt);
            if (!bank.isUsernameTaken(username)) {
                return username;
            }
            System.out.println("Username '" + username + "' is already taken. Please choose another one.");
        }
    }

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

    private double readNonNegativeDouble(String prompt) {
        while (true) {
            double val = readDouble(prompt);
            if (val >= 0) {
                return val;
            }
            System.out.println("Amount cannot be negative. Please enter 0 or a positive number.");
        }
    }

    private double readPositiveDouble(String prompt) {
        while (true) {
            double val = readDouble(prompt);
            if (val > 0) {
                return val;
            }
            System.out.println("Amount must be greater than 0. Please try again.");
        }
    }
}