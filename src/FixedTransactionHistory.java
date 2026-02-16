public class FixedTransactionHistory implements TransactionHistory {
    private final Transaction[] items;
    private int size;

    public FixedTransactionHistory(int capacity) {
        this.items = new Transaction[capacity];
        this.size = 0;
    }

    @Override
    public void add(Transaction tx) {
        if (tx == null) return;
        if (size >= items.length) {
            System.out.println((AnsiColor.RED + "[!] Transaction history is full (capacity = " + items.length + ")." + AnsiColor.RESET));
            return;
        }
        items[size++] = tx;
    }

    @Override
    public void printAll() {
        if (isEmpty()) {
            System.out.println(AnsiColor.RED + "[!] No transaction history found." + AnsiColor.RESET);
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println(AnsiColor.PURPLE + "=".repeat(70) + AnsiColor.RESET);
            System.out.print(items[i].toString());
        }
        System.out.println(AnsiColor.PURPLE + "=".repeat(70) + AnsiColor.RESET);
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }
}
