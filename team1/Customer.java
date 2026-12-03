package team1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Customer extends Person {
    private List<String> accounts;
    private String status;
    private String registrationDate;

    public Customer(String personId, String firstName, String lastName,
                    String nationalId, String phone, String email,
                    String username, String password) {
        super(personId, firstName, lastName, nationalId, phone, email, username, password);
        this.accounts = new ArrayList<>();
        this.status = "ACTIVE";
        this.registrationDate = LocalDate.now().toString();
    }

    public Customer(String personId, String firstName, String lastName,
                    String nationalId, String phone, String email,
                    String username, String password,
                    String status, String registrationDate) {
        super(personId, firstName, lastName, nationalId, phone, email, username, password);
        this.accounts = new ArrayList<>();
        setStatus(status);
        setRegistrationDate(registrationDate);
    }

    public List<String> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<String> accounts) {
        if (accounts == null) {
            throw new IllegalArgumentException("Accounts list cannot be null.");
        }
        this.accounts = accounts;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status cannot be empty.");
        }
        this.status = status.trim().toUpperCase();
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(String registrationDate) {
        if (registrationDate == null || registrationDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Registration date cannot be empty.");
        }
        this.registrationDate = registrationDate.trim();
    }

    public static void main(String[] args) {
        Customer sampleCustomer = new Customer(
                "C201", "Test", "User", "29905051234567",
                "01012345678", "test.user@example.com", "test_user", "Secret123"
        );
        System.out.println("Created Customer: " + sampleCustomer.getFullName());
        System.out.println("Status: " + sampleCustomer.getStatus());
        System.out.println("Registration Date: " + sampleCustomer.getRegistrationDate());
    }
}