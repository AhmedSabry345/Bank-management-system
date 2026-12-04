package team3;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String bankName;
    private final List<Customer> customers;
    private final List<Employee> employees;
    private final List<Account> accounts;

    public Bank(String bankName) {
        if (bankName == null || bankName.trim().isEmpty()) {
            throw new IllegalArgumentException("Bank name cannot be empty.");
        }
        this.bankName = bankName.trim();
        this.customers = new ArrayList<>();
        this.employees = new ArrayList<>();
        this.accounts = new ArrayList<>();
    }

    public String getBankName() {
        return bankName;
    }

    public List<Customer> getCustomers() {
        return new ArrayList<>(customers);
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public boolean isUsernameTaken(String username) {
        if (username == null) return false;
        String clean = username.trim();
        for (Customer c : customers) {
            if (c.getUsername().equalsIgnoreCase(clean)) {
                return true;
            }
        }
        for (Employee e : employees) {
            if (e.getUsername().equalsIgnoreCase(clean)) {
                return true;
            }
        }
        return false;
    }

    public boolean registerCustomer(Customer newCustomer, String username) {
        if (newCustomer == null || username == null || username.trim().isEmpty()) {
            System.out.println("Error: Invalid customer data or username!");
            return false;
        }
        String cleanUsername = username.trim();
        for (Customer c : customers) {
            if (c.getPersonId().equals(newCustomer.getPersonId())) {
                System.out.println("Error: Customer already exists!");
                return false;
            }
        }
        if (isUsernameTaken(cleanUsername)) {
            System.out.println("Error: Username is already taken!");
            return false;
        }
        newCustomer.setUsername(cleanUsername);
        customers.add(newCustomer);
        newCustomer.signUp();
        System.out.println("Customer registered successfully!");
        return true;
    }

    public void registerEmployee(Employee newEmployee) {
        if (newEmployee == null) {
            System.out.println("Error: Invalid employee data!");
            return;
        }
        for (Employee e : employees) {
            if (e.getEmployeeId().equals(newEmployee.getEmployeeId())) {
                System.out.println("Error: Employee ID already exists!");
                return;
            }
        }
        if (isUsernameTaken(newEmployee.getUsername())) {
            System.out.println("Error: Username is already taken!");
            return;
        }
        employees.add(newEmployee);
        Person.registerStaff(newEmployee);
    }

    public void registerAccount(Account account) {
        if (account != null) {
            accounts.add(account);
        }
    }

    public Customer findCustomerById(String customerId) {
        if (customerId == null) return null;
        for (Customer c : customers) {
            if (c.getPersonId().equals(customerId.trim())) {
                return c;
            }
        }
        System.out.println("Customer with ID [" + customerId + "] not found.");
        return null;
    }

    public Account findAccount(String accountNumber) {
        if (accountNumber == null) return null;
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber.trim())) {
                return acc;
            }
        }
        System.out.println("Account [" + accountNumber + "] not found.");
        return null;
    }

    public Person authenticate(String username, String password) {
        if (username == null || password == null) {
            System.out.println("Authentication failed: Invalid input.");
            return null;
        }
        String cleanUser = username.trim();
        String cleanPass = password.trim();

        for (Customer c : customers) {
            if (c.getUsername().equals(cleanUser)) {
                if (c.getPassword().equals(cleanPass)) {
                    return c;
                } else {
                    System.out.println("Authentication failed: Incorrect password.");
                    return null;
                }
            }
        }

        for (Employee e : employees) {
            if (e.getUsername().equals(cleanUser)) {
                if (e.getPassword().equals(cleanPass)) {
                    return e;
                } else {
                    System.out.println("Authentication failed: Incorrect password.");
                    return null;
                }
            }
        }

        System.out.println("Authentication failed: User [" + username + "] not found.");
        return null;
    }

    public boolean removeEmployee(String employeeId) {
        if (employeeId == null) return false;
        String cleanId = employeeId.trim();
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getEmployeeId().equals(cleanId)) {
                employees.remove(i);
                return true;
            }
        }
        return false;
    }
}