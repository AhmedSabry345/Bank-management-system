package team3;

import java.util.Date;

public abstract class Account {

    public enum AccountStatus {
        ACTIVE, FROZEN, CLOSED
    }

    // ===== Fields (Matching UML) =====
    private String accountNumber;
    private double balance;
    private String currency;
    private Date openDate;
    private AccountStatus status;
    private String ownerId;

    // ===== Constructor =====
    public Account(String accountNumber, double initialBalance,
                   String currency, String ownerId) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number is required.");
        }
        if (currency == null || currency.trim().isEmpty()) {
            throw new IllegalArgumentException("Currency is required.");
        }
        if (ownerId == null || ownerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner ID is required.");
        }

        this.accountNumber = accountNumber.trim();
        this.balance = initialBalance;
        this.currency = currency.trim();
        this.openDate = new Date();
        this.status = AccountStatus.ACTIVE;
        this.ownerId = ownerId.trim();
    }

    // ===== Getters =====
    public String getAccountNumber() { return accountNumber; }
    public double getBalance()       { return balance; }
    public String getCurrency()      { return currency; }
    public Date getOpenDate()        { return new Date(openDate.getTime()); }
    public AccountStatus getStatus() { return status; }
    public String getOwnerId()       { return ownerId; }

    // ===== Core Operations (Matching UML) =====

    public void deposit(double amount) {
        checkActive();
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than 0.");
        }
        balance += amount;
    }

    public abstract void withdraw(double amount);

    public void transfer(Account toAccount, double amount) {
        checkActive();
        if (toAccount == null) {
            throw new IllegalArgumentException("Destination account cannot be null.");
        }
        if (toAccount == this) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than 0.");
        }

        toAccount.checkActive();
        this.withdraw(amount);
        try {
            toAccount.deposit(amount);
        } catch (RuntimeException e) {
            this.deposit(amount); // Rollback on failure
            throw e;
        }
    }

    // ===== Status Management (Matching UML) =====

    public void freeze() {
        if (status == AccountStatus.CLOSED) {
            throw new IllegalStateException("Cannot freeze a closed account.");
        }
        if (status == AccountStatus.FROZEN) {
            throw new IllegalStateException("Account is already frozen.");
        }
        status = AccountStatus.FROZEN;
    }

    public void unfreeze() {
        if (status == AccountStatus.CLOSED) {
            throw new IllegalStateException("Cannot unfreeze a closed account.");
        }
        if (status == AccountStatus.ACTIVE) {
            throw new IllegalStateException("Account is already active (not frozen).");
        }
        status = AccountStatus.ACTIVE;
    }

    public void close() {
        if (balance != 0) {
            throw new IllegalStateException("Cannot close an account with a non-zero balance.");
        }
        status = AccountStatus.CLOSED;
    }

    // ===== Protected Helpers =====

    protected void setBalance(double newBalance) {
        this.balance = newBalance;
    }

    protected void checkActive() {
        if (status != AccountStatus.ACTIVE) {
            throw new IllegalStateException("Operation denied: Account is " + status + ".");
        }
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                ", currency='" + currency + '\'' +
                ", status=" + status +
                ", ownerId='" + ownerId + '\'' +
                '}';
    }

    // ============================================================
    // ===== MAIN — Testing All Account Methods =====
    // ============================================================
    public static void main(String[] args) {

        class TestAccount extends Account {
            public TestAccount(String accNum, double bal, String curr, String owner) {
                super(accNum, bal, curr, owner);
            }

            @Override
            public void withdraw(double amount) {
                checkActive();
                if (amount <= 0) {
                    throw new IllegalArgumentException("Withdrawal amount must be greater than 0.");
                }
                if (amount > getBalance()) {
                    throw new IllegalStateException("Insufficient funds.");
                }
                setBalance(getBalance() - amount);
            }
        }

        System.out.println("========== 1) Creating Two Accounts ==========");
        TestAccount acc1 = new TestAccount("ACC1001", 1000.0, "EGP", "C201");
        TestAccount acc2 = new TestAccount("ACC1002", 500.0, "EGP", "C201");
        System.out.println("Account 1: " + acc1);
        System.out.println("Account 2: " + acc2);

        System.out.println("\n========== 2) Testing deposit() & withdraw() ==========");
        acc1.deposit(200);
        System.out.println("After depositing 200 -> acc1 balance = " + acc1.getBalance());
        acc1.withdraw(150);
        System.out.println("After withdrawing 150 -> acc1 balance = " + acc1.getBalance());

        System.out.println("\n========== 3) Testing transfer() ==========");
        acc1.transfer(acc2, 300);
        System.out.println("After transferring 300: acc1=" + acc1.getBalance()
                + ", acc2=" + acc2.getBalance());

        System.out.println("\n========== 4) Testing freeze() / unfreeze() ==========");
        acc2.freeze();
        System.out.println("acc2 status after freeze: " + acc2.getStatus());

        try {
            acc2.deposit(100);
            System.out.println("[FAIL] Deposit should not succeed on a frozen account.");
        } catch (IllegalStateException e) {
            System.out.println("[PASS] Expected exception: " + e.getMessage());
        }

        acc2.unfreeze();
        System.out.println("acc2 status after unfreeze: " + acc2.getStatus());

        System.out.println("\n========== 5) Testing close() ==========");
        try {
            acc1.close();
            System.out.println("[FAIL] Account with non-zero balance should not close.");
        } catch (IllegalStateException e) {
            System.out.println("[PASS] Expected exception: " + e.getMessage());
        }

        acc1.withdraw(acc1.getBalance());
        acc1.close();
        System.out.println("acc1 status after closing: " + acc1.getStatus());

        System.out.println("\n========== All Tests Completed ==========");
    }
}