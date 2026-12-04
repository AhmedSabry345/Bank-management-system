package team3;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Customer extends Person {
    private List<String> accounts;
    private final List<Account> accountObjects;
    private String status;
    private String registrationDate;
    private static int accountCounter = 1001;

    public Customer(String firstName, String lastName,
                    String nationalId, String phone, String email,
                    String username, String password) {
        super(firstName, lastName, nationalId, phone, email, username, password);
        this.accounts = new ArrayList<>();
        this.accountObjects = new ArrayList<>();
        this.status = "ACTIVE";
        this.registrationDate = LocalDate.now().toString();
    }

    public Customer(String firstName, String lastName,
                    String nationalId, String phone, String email,
                    String username, String password,
                    String status, String registrationDate) {
        super(firstName, lastName, nationalId, phone, email, username, password);
        this.accounts = new ArrayList<>();
        this.accountObjects = new ArrayList<>();
        setStatus(status);
        setRegistrationDate(registrationDate);
    }

    public List<String> getAccounts() {
        return accounts;
    }

    public List<Account> getAccountObjects() {
        return accountObjects;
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

    public Account openAccount(String currency, double initialDeposit) {
        String accNum = "ACC-" + accountCounter;
        Account newAcc = new Account(accNum, initialDeposit, currency, getPersonId()) {
            @Override
            public void withdraw(double amount) {
                checkActive();
                if (amount <= 0) {
                    throw new IllegalArgumentException("Withdrawal amount must be greater than 0.");
                }
                if (amount > getBalance()) {
                    throw new IllegalStateException("Insufficient balance.");
                }
                setBalance(getBalance() - amount);
            }
        };
        accountCounter++;
        accountObjects.add(newAcc);
        accounts.add(accNum);
        return newAcc;
    }

    public Account findAccount(String accountNumber) {
        if (accountNumber == null) return null;
        for (Account acc : accountObjects) {
            if (acc.getAccountNumber().equals(accountNumber.trim())) {
                return acc;
            }
        }
        return null;
    }

    public void closeAccount(String accountNumber) {
        Account acc = findAccount(accountNumber);
        if (acc == null) {
            throw new IllegalArgumentException("Account not found.");
        }
        acc.close();
    }

    public double getTotalBalance() {
        double total = 0;
        for (Account acc : accountObjects) {
            if (acc.getStatus() != Account.AccountStatus.CLOSED) {
                total += acc.getBalance();
            }
        }
        return total;
    }

    public void deposit(String accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc == null) {
            throw new IllegalArgumentException("Account not found.");
        }
        acc.deposit(amount);
    }

    public void withdraw(String accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc == null) {
            throw new IllegalArgumentException("Account not found.");
        }
        acc.withdraw(amount);
    }
}