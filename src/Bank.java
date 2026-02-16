public class Bank {
    private final Account[] accounts;
    private int size;

    public Bank(int capacity) {
        this.accounts = new Account[capacity];
        this.size = 0;
    }

    public boolean add(Account account) {
        if (account == null) return false;
        if (size >= accounts.length) {
            System.out.println(AnsiColor.RED + "[!] Bank storage is full." + AnsiColor.RESET);
            return false;
        }
        accounts[size++] = account;
        return true;
    }

    public Account findByAccountNumber(String accNo) {
        if (accNo == null) return null;
        for (int i = 0; i < size; i++) {
            if (accounts[i] != null && !accounts[i].isDeleted()
                    && accounts[i].getAccountNumber().equals(accNo)) {
                return accounts[i];
            }
        }
        return null;
    }

    public boolean hasAnyAccount() {
        for (int i = 0; i < size; i++) {
            if (accounts[i] != null && !accounts[i].isDeleted()) return true;
        }
        return false;
    }

    public void showAllAccountsInfo() {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (accounts[i] != null && !accounts[i].isDeleted()) {
                accounts[i].displayAccountInfo();
                found = true;
            }
        }
        if (!found) System.out.println(AnsiColor.RED + "[!] No accounts found." + AnsiColor.RESET);
    }

    public void deleteAccount(Account acc) {
        if (acc == null) return;

        if (acc instanceof AbstractAccount) {
            AbstractAccount a = (AbstractAccount) acc;
            if (!a.canDelete()) {
                System.out.println(AnsiColor.YELLOW + "[!] Cannot delete. Balance must be 0!" + AnsiColor.RESET);
                return;
            }
            a.markDeleted();
            System.out.println(AnsiColor.GREEN + "[*] Account deleted successfully!" + AnsiColor.RESET);
        }
    }
}
