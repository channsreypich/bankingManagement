import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private static int AUTO_ID = 100000;

    private final int id;
    private final TransactionType type;
    private final LocalDateTime time;
    private final String fromAccount;
    private final String toAccount;
    private final double amount;
    private final String remark;

    public Transaction(TransactionType type, String fromAccount, String toAccount, double amount, String remark) {
        this.id = ++AUTO_ID;
        this.type = type;
        this.time = LocalDateTime.now();
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.remark = (remark == null) ? "" : remark.trim();
    }

    public int getId() { return id; }
    public TransactionType getType() { return type; }
    public LocalDateTime getTime() { return time; }
    public String getFromAccount() { return fromAccount; }
    public String getToAccount() { return toAccount; }
    public double getAmount() { return amount; }
    public String getRemark() { return remark; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MM dd, yyyy HH:mm:ss");
        return String.format(
                "Transaction ID : %d%nTransaction Type : %s%nTransaction Date : %s%nFrom Account : %s%nTo Account : %s%nAmount : $%.2f%nRemark : %s%n",
                id, type, time.format(fmt),
                (fromAccount == null ? "-" : fromAccount),
                (toAccount == null ? "-" : toAccount),
                amount, (remark.isEmpty() ? "-" : remark)
        );
    }
}
