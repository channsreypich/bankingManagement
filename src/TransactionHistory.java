public interface TransactionHistory {
    void add(Transaction tx);
    void printAll();
    boolean isEmpty();
}
