public interface Account {
    void deposit(double amount, String remark);
    void withdraw(double amount, String remark);
    void transfer(double amount, Account targetAccount, String remark);
    void displayAccountInfo();
    void displayTransactionHistory();

    String getAccountNumber();
    String getUserName();
    double getBalance();
    boolean isDeleted();
}
