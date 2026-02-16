import java.time.LocalDate;

public abstract class AbstractAccount implements Account {
    protected final String accountNumber;
    protected final String userName;
    protected final LocalDate dateOfBirth;
    protected final Gender gender;
    protected final String phoneNumber;

    protected double balance;
    protected boolean deleted;
    protected final TransactionHistory history;

    protected AbstractAccount(String accountNumber, String userName, LocalDate dob, Gender gender, String phoneNumber) {
        this.accountNumber = accountNumber;
        this.userName = userName;
        this.dateOfBirth = dob;
        this.gender = gender;
        this.phoneNumber = phoneNumber;

        this.balance = 0.0;
        this.deleted = false;
        this.history = new FixedTransactionHistory(200);

        history.add(new Transaction(TransactionType.ACCOUNT_CREATED, null, accountNumber, 0.0, "Account created"));
    }

    @Override
    public void deposit(double amount, String remark) {
        if (deleted) {
            System.out.println(AnsiColor.GREEN + "[!] This account is deleted." + AnsiColor.RESET);
            return;
        }
        if (amount <= 0) {
            System.out.println(AnsiColor.RED + "[!] Deposit amount is invalid!" + AnsiColor.RESET);
            return;
        }
        balance += amount;
        history.add(new Transaction(TransactionType.DEPOSIT, null, accountNumber, amount, remark));
        System.out.println(AnsiColor.GREEN + "[*] Deposited Successfully!"+ AnsiColor.RESET);
        System.out.printf("Total Balance : $%.2f%n", balance);
    }

    @Override
    public void withdraw(double amount, String remark) {
        if (deleted) {
            System.out.println(AnsiColor.GREEN + "[!] This account is deleted." + AnsiColor.RESET);
            return;
        }
        if (amount <= 0) {
            System.out.println(AnsiColor.RED + "[!] Withdraw amount is invalid!" + AnsiColor.RESET);
            return;
        }
        if (amount > balance) {
            System.out.printf("[!] Insufficient funds to withdraw! Total Balance = $%.2f%n", balance);
            return;
        }
        balance -= amount;
        history.add(new Transaction(TransactionType.WITHDRAW, accountNumber, null, amount, remark));
        System.out.println(AnsiColor.GREEN + "[*] Withdraw Successfully!" + AnsiColor.RESET);
        System.out.printf("Total Balance : $%.2f%n", balance);
    }

    @Override
    public void transfer(double amount, Account targetAccount, String remark) {
        if (deleted) {
            System.out.println(AnsiColor.GREEN + "[!] This account is deleted."+ AnsiColor.RESET);
            return;
        }
        if (targetAccount == null || targetAccount.isDeleted()) {
            System.out.println(AnsiColor.RED + "[!] Target account not available."+ AnsiColor.RESET);
            return;
        }
        if (amount <= 0) {
            System.out.println(AnsiColor.RED + "[!] Transfer amount is invalid!"+ AnsiColor.RESET);
            return;
        }
        if (amount > balance) {
            System.out.printf("[!] Insufficient funds to transfer! Total Balance = $%.2f%n", balance);
            return;
        }

        balance -= amount;
        history.add(new Transaction(TransactionType.TRANSFER_OUT, accountNumber, targetAccount.getAccountNumber(), amount, remark));

        if (targetAccount instanceof AbstractAccount) {
            AbstractAccount tgt = (AbstractAccount) targetAccount;
            tgt.balance += amount;
            tgt.history.add(new Transaction(TransactionType.TRANSFER_IN, accountNumber, tgt.accountNumber, amount, remark));
        }

        System.out.println(AnsiColor.GREEN + "[*] Transferred Successfully!"+ AnsiColor.RESET);
        System.out.printf("From %s -> To %s, Amount: $%.2f%n", accountNumber, targetAccount.getAccountNumber(), amount);
        System.out.printf("Your Total Balance : $%.2f%n", balance);
    }

    @Override
    public void displayTransactionHistory() {
        System.out.println("============== " + getAccountTypeName() + " Transaction History ==============");
        history.printAll();
    }

    @Override
    public String getAccountNumber() { return accountNumber; }

    @Override
    public String getUserName() { return userName; }

    @Override
    public double getBalance() { return balance; }

    @Override
    public boolean isDeleted() { return deleted; }

    public boolean canDelete() {
        return !deleted && balance == 0.0;
    }

    public void markDeleted() {
        deleted = true;
        history.add(new Transaction(TransactionType.ACCOUNT_DELETED, accountNumber, null, 0.0, "Account deleted"));
    }

    protected abstract String getAccountTypeName();
}
