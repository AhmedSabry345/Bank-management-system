package team3;

public class Bank {
    public String bankName;
    public Customer[] customers;
    public Employee[] employees;
    public int customerCount;
    public int employeeCount;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.customers = new team3.Customer[100];
        this.employees = new team3.Employee[50];
        this.customerCount = 0;
        this.employeeCount = 0;
    }


    public void registerCustomer(team3.Customer newCustomer, String username) {
        if (customerCount >= customers.length) {
            System.out.println("Error: Bank customer capacity is full!");
            return;
        }

        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getPersonId().equals(newCustomer.getPersonId())) {
                System.out.println("Error: Customer already exists!");
                return;
            }
            if (customers[i].getUsername().equals(username)) {
                System.out.println("Error: Username is already taken!");
                return;
            }
        }

        newCustomer.username = username;
        customers[customerCount] = newCustomer;
        customerCount++;
        System.out.println("Customer registered successfully!");
    }

    public void createDummyData() {
        employees[0] = new team3.Employee("E1", "Tarek", "Manager");
        employees[1] = new team3.Employee("E2", "Sara", "Teller");
        employees[2] = new team3.Employee("E3", "Omar", "Support");
        employeeCount = 3;

        team3.Customer c1 = new team3.Customer("C1", "Ahmed");
        team3.Customer c2 = new team3.Customer("C2", "Mona");
        team3.Customer c3 = new team3.Customer("C3", "Youssef");

        registerCustomer(c1, "ahmed123");
        registerCustomer(c2, "mona_s");
        registerCustomer(c3, "youssef99");
    }


    public team3.Customer findCustomerById(String customerId) {
        if (customerId == null) return null;

        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getPersonId().equals(customerId)) {
                return customers[i];
            }
        }
        System.out.println("Customer with ID [" + customerId + "] not found.");
        return null;
    }

    public Account findAccount(String accountNumber) {
        if (accountNumber == null) return null;

        for (int i = 0; i < customerCount; i++) {

            Account acc = customers[i].findAccount(accountNumber);
            if (acc != null) {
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

        for (int i = 0; i < customerCount; i++) {
            if (customers[i].username != null && customers[i].username.equals(username)) {
                if (customers[i].password != null && customers[i].password.equals(password)) {
                    System.out.println("Login successful! Welcome Customer: " + customers[i].name);
                    return customers[i];
                } else {
                    System.out.println("Authentication failed: Incorrect password.");
                    return null;
                }
            }
        }

        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].username != null && employees[i].username.equals(username)) {
                if (employees[i].password != null && employees[i].password.equals(password)) {
                    System.out.println("Login successful! Welcome Employee: " + employees[i].name);
                    return employees[i];
                } else {
                    System.out.println("Authentication failed: Incorrect password.");
                    return null;
                }
            }
        }

        System.out.println("Authentication failed: User [" + username + "] not found.");
        return null;
    }

    public static void main(String[] args) {
        Bank myBank = new Bank("NBE - National Bank");
        myBank.createDummyData();

        System.out.println("\n--- 1. Testing Duplicate Registration ---");
        Customer duplicateId = new Customer("C1", "Ali");
        myBank.registerCustomer(duplicateId, "ali_new");

        Customer duplicateUser = new Customer("C4", "Heba");
        myBank.registerCustomer(duplicateUser, "ahmed123");

        System.out.println("\n--- 2. Testing Find Customer ---");
        Customer found = myBank.findCustomerById("C2");
        if (found != null) {
            System.out.println("Found Customer: " + found.name);
        }
        myBank.findCustomerById("C99");

        System.out.println("\n--- 3. Testing Authentication ---");
        myBank.authenticate("ahmed123", "1234");
        myBank.authenticate("ahmed123", "wrongPass");
        myBank.authenticate("unknownUser", "1234");
    }
}