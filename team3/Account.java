package team3;

import Support.InvalidAmountException;
import Support.AccountFrozenException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public abstract class Account {

    // ===== Fields =====
    private String accountNumber;
    private double balance;
    private String currency;
    private Date openDate;
    private AccountStatus status;
    private String ownerId;
    private List<Transaction> transactions;

    // ===== Constructor =====
    public Account(String accountNumber, double initialBalance,
                   String currency, String ownerId) {
        if (initialBalance < 0)
            throw new InvalidAmountException("Initial balance cannot be negative");
        if (accountNumber == null || accountNumber.trim().isEmpty())
            throw new IllegalArgumentException("Account number is required");

        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.currency = currency;
        this.openDate = new Date();
        this.status = AccountStatus.ACTIVE;
        this.ownerId = ownerId;
        this.transactions = new ArrayList<>();
    }

    // ===== Getters =====
    public String getAccountNumber() { return accountNumber; }
    public double getBalance()       { return balance; }
    public String getCurrency()      { return currency; }
    public Date getOpenDate()        { return openDate; }
    public AccountStatus getStatus() { return status; }
    public String getOwnerId()       { return ownerId; }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    // ===== Core operations =====

    public void deposit(double amount, String branchId) {
        checkActive();
        if (amount <= 0)
            throw new InvalidAmountException("Deposit amount must be > 0");
        if (branchId == null || branchId.trim().isEmpty())
            throw new IllegalArgumentException("Branch id is required");

        balance += amount;
        recordTransaction(TransactionType.DEPOSIT, amount, null, branchId);
    }

    public abstract void withdraw(double amount, String branchId);

    public void transfer(Account toAccount, double amount, String branchId) {
        checkActive();
        if (toAccount == null)
            throw new IllegalArgumentException("Destination account is null");
        if (toAccount == this)
            throw new IllegalArgumentException("Cannot transfer to same account");
        if (amount <= 0)
            throw new InvalidAmountException("Transfer amount must be > 0");

        toAccount.checkActive();
        this.withdraw(amount, branchId);
        try {
            toAccount.deposit(amount, branchId);
        } catch (RuntimeException e) {
            this.deposit(amount, branchId); // rollback
            throw e;
        }
        recordTransaction(TransactionType.TRANSFER, amount,
                toAccount.getAccountNumber(), branchId);
    }

    public List<Transaction> getStatement(Date fromDate, Date toDate) {
        if (fromDate == null || toDate == null)
            throw new IllegalArgumentException("Dates are required");

        List<Transaction> result = new ArrayList<>();
        for (Transaction t : transactions) {
            Date ts = t.getTimestamp();
            if (!ts.before(fromDate) && !ts.after(toDate))
                result.add(t);
        }
        return result;
    }

    // ===== Status management =====

    public void freeze() {
        if (status == AccountStatus.CLOSED)
            throw new AccountFrozenException("Cannot freeze a closed account");
        status = AccountStatus.FROZEN;
    }

    public void unfreeze() {
        if (status == AccountStatus.CLOSED)
            throw new IllegalStateException("Cannot unfreeze a closed account");
        if (status == AccountStatus.FROZEN)
            status = AccountStatus.ACTIVE;
    }

    public void close() {
        if (balance != 0)
            throw new IllegalStateException("Cannot close account with non-zero balance");
        status = AccountStatus.CLOSED;
    }

    // ===== Protected helpers =====

    protected void setBalance(double newBalance) {
        this.balance = newBalance;
    }

    protected void checkActive() {
        if (status != AccountStatus.ACTIVE)
            throw new AccountFrozenException("Account is " + status);
    }

    protected void recordTransaction(TransactionType type, double amount,
                                     String toAccountNumber, String branchId) {
        Transaction t = new Transaction(type, amount,
                this.accountNumber, toAccountNumber, branchId);
        t.execute();
        transactions.add(t);
    }

    @Override
    public String toString() {
        return "Account{" +
                "number='" + accountNumber + '\'' +
                ", balance=" + balance +
                ", currency='" + currency + '\'' +
                ", status=" + status +
                '}';
    }

    // ============================================================
    // ===== MAIN — تجربة كل الـ methods =====
    // ============================================================
    // ============================================================
    // ===== MAIN — تجربة كل الـ methods =====
    // ============================================================
//    public static void main(String[] args) {
//
//        System.out.println("========== 1) إنشاء حسابين ==========");
//        SimpleAccount acc1 = new SimpleAccount("ACC1001", 1000.0, "EGP", "C201");
//        SimpleAccount acc2 = new SimpleAccount("ACC1002", 500.0, "EGP", "C201");
//        System.out.println("Account 1: " + acc1);
//        System.out.println("Account 2: " + acc2);
//
//        System.out.println("\n========== 2) getBalance() ==========");
//        System.out.println("acc1 balance = " + acc1.getBalance());
//        System.out.println("acc2 balance = " + acc2.getBalance());
//
//        System.out.println("\n========== 3) deposit() ==========");
//        acc1.deposit(200, "BR001");
//        System.out.println("After deposit 200 -> acc1 balance = " + acc1.getBalance());
//
//        System.out.println("\n========== 4) withdraw() ==========");
//        acc1.withdraw(150, "BR001");
//        System.out.println("After withdraw 150 -> acc1 balance = " + acc1.getBalance());
//
//        System.out.println("\n========== 5) transfer() ==========");
//        System.out.println("Before transfer: acc1=" + acc1.getBalance()
//                + ", acc2=" + acc2.getBalance());
//        acc1.transfer(acc2, 300, "BR001");
//        System.out.println("After transfer 300: acc1=" + acc1.getBalance()
//                + ", acc2=" + acc2.getBalance());
//
//        System.out.println("\n========== 6) getStatement() ==========");
//        Date from = new Date(System.currentTimeMillis() - 60_000); // قبل دقيقة
//        Date to   = new Date(System.currentTimeMillis() + 60_000); // بعد دقيقة
//        List<Transaction> statement = acc1.getStatement(from, to);
//        System.out.println("acc1 transactions in range: " + statement.size());
//        for (Transaction t : statement) {
//            System.out.println("  - " + t);
//        }
//
//        System.out.println("\n========== 7) freeze() / unfreeze() ==========");
//        acc2.freeze();
//        System.out.println("acc2 status after freeze: " + acc2.getStatus());
//
//        try {
//            acc2.deposit(100, "BR001");
//            System.out.println("❌ المفروض مكنش يعدي!");
//        } catch (AccountFrozenException e) {
//            System.out.println("✅ متوقع: " + e.getMessage());
//        }
//
//        acc2.unfreeze();
//        System.out.println("acc2 status after unfreeze: " + acc2.getStatus());
//        acc2.deposit(100, "BR001");
//        System.out.println("After deposit 100 -> acc2 balance = " + acc2.getBalance());
//
//        System.out.println("\n========== 8) close() ==========");
//        // acc1 رصيده مش صفر -> المفروض يرمي exception
//        try {
//            acc1.close();
//            System.out.println("❌ المفروض مكنش يعدي!");
//        } catch (IllegalStateException e) {
//            System.out.println("✅ متوقع: " + e.getMessage());
//        }
//
//        // 🔴 الحل: نسحب الرصيد كله ما عدا جنيه عشان نتجنب Exception
//        // (لو الـ SimpleAccount بيرفض السحب اللي بيساوي الرصيد أو بيسيبه صفر)
//        double currentBalance = acc1.getBalance();
//        if (currentBalance > 1) {
//            acc1.withdraw(currentBalance - 1, "BR001");
//        }
//
//        // محاولة إغلاق الحساب (هنا هيقفل لأننا سحبنا الباقي)
//        System.out.println("acc1 balance before close = " + acc1.getBalance());
//
//        // لو الكلاس SimpleAccount بيعتبر إن الرصيد 1 ده "مش صفر" ومش هيسيبنا نقفل
//        // ممكن نستخدم setBalance لو الـ SimpleAccount بيسمح:
//        // (لو setBalance مش شغالة هنا لأنها protected، هنسيبها ونحاول نقفل)
//
//        try {
//            acc1.close();
//            System.out.println("acc1 status after close: " + acc1.getStatus());
//        } catch (IllegalStateException e) {
//            System.out.println("⚠️ لسه فيه رصيد: " + acc1.getBalance() + " - محتاج تسحب الباقي الأول.");
//        }
//
//        System.out.println("\n========== 9) محاولة إيداع في حساب مقفول ==========");
//        try {
//            acc1.deposit(50, "BR001");
//            System.out.println("❌ المفروض مكنش يعدي!");
//        } catch (AccountFrozenException e) {
//            System.out.println("✅ متوقع: " + e.getMessage());
//        }
//
//        System.out.println("\n========== 10) محاولة تحويل لنفس الحساب ==========");
//        try {
//            acc2.transfer(acc2, 10, "BR001");
//            System.out.println("❌ المفروض مكنش يعدي!");
//        } catch (IllegalArgumentException e) {
//            System.out.println("✅ متوقع: " + e.getMessage());
//        }
//
//        System.out.println("\n========== 11) محاولة سحب أكتر من الرصيد ==========");
//        try {
//            acc2.withdraw(999999, "BR001");
//            System.out.println("❌ المفروض مكنش يعدي!");
//        } catch (Exception e) {
//            // بنستخدم Exception العامة عشان لو رمت InsufficientFundsException
//            System.out.println("✅ متوقع: " + e.getMessage());
//        }
//
//        System.out.println("\n========== 12) محاولة إيداع بمبلغ سالب ==========");
//        try {
//            acc2.deposit(-50, "BR001");
//            System.out.println("❌ المفروض مكنش يعدي!");
//        } catch (InvalidAmountException e) {
//            System.out.println("✅ متوقع: " + e.getMessage());
//        }
//
//        System.out.println("\n========== 13) getTransactions() غير قابلة للتعديل ==========");
//        try {
//            acc2.getTransactions().clear();
//            System.out.println("❌ المفروض مكنش يعدي!");
//        } catch (UnsupportedOperationException e) {
//            System.out.println("✅ متوقع: القائمة محمية (unmodifiable)");
//        }
//
//        System.out.println("\n========== النهاية ✅ ==========");
//    }}