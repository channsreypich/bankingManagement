import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Bank bank = new Bank(100);

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = InputValidator.readMenuChoice(sc, 1, 8);

            switch (choice) {
                case 1: createAccountMenu(); break;
                case 2: depositMenu(); break;
                case 3: withdrawMenu(); break;
                case 4: transferMenu(); break;
                case 5: transactionHistoryMenu(); break;
                case 6: bank.showAllAccountsInfo(); pressEnter(); break;
                case 7: deleteMenu(); break;
                case 8: System.out.println("Bye!"); return;
            }
        }
    }

    private static void showMenu() {
        System.out.println(AnsiColor.PURPLE + "---------------------------------------------------------" + AnsiColor.RESET);
        System.out.println(AnsiColor.PURPLE + "|                 Online Banking System                  |" + AnsiColor.RESET);
        System.out.println(AnsiColor.PURPLE + "---------------------------------------------------------" + AnsiColor.RESET);
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Transfer Money");
        System.out.println("5. View Transaction History");
        System.out.println("6. Display Account Information");
        System.out.println("7. Delete Account");
        System.out.println("8. Exit");
    }

    private static void createAccountMenu() {
        System.out.println(AnsiColor.PURPLE + ">>>>>>>>>>>>>>>>>>> Creating Account <<<<<<<<<<<<<<<<<<<" + AnsiColor.RESET);
        System.out.println("1. Checking Account");
        System.out.println("2. Saving Account");
        System.out.println("3. Back");

        int type = InputValidator.readMenuChoice(sc, 1, 3);
        if (type == 3) return;

        String user = InputValidator.readUsername(sc);
        LocalDate dob = InputValidator.readDobAgeOver16(sc);
        Gender gender = InputValidator.readGender(sc);
        String phone = InputValidator.readPhone(sc);

        String accNo = AccountNumberGenerator.generate9Digits(bank);

        Account account;
        if (type == 1) {
            account = new CheckingAccount(accNo, user, dob, gender, phone);
            bank.add(account);
            System.out.println(AnsiColor.GREEN + "[*] Checking Account created successfully!" + AnsiColor.RESET);
        } else {
            account = new SavingAccount(accNo, user, dob, gender, phone);
            bank.add(account);
            System.out.println(AnsiColor.GREEN + "[*] Saving Account created successfully!" + AnsiColor.RESET);
        }

        System.out.println("[+] Account Number: " + accNo);
        pressEnter();
    }

    private static void depositMenu() {
        if (!bank.hasAnyAccount()) {
            System.out.println(AnsiColor.RED + "[!] You don't have any account yet!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        String accNo = InputValidator.readAccountNumber(sc);
        Account acc = bank.findByAccountNumber(accNo);
        if (acc == null) {
            System.out.println(AnsiColor.RED + "[!] Account not found!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        double amount = InputValidator.readPositiveAmount(sc, "Deposit");
        String remark = InputValidator.readRemark(sc);
        acc.deposit(amount, remark);
        pressEnter();
    }

    private static void withdrawMenu() {
        if (!bank.hasAnyAccount()) {
            System.out.println(AnsiColor.RED + "[!] You don't have any account yet!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        String accNo = InputValidator.readAccountNumber(sc);
        Account acc = bank.findByAccountNumber(accNo);
        if (acc == null) {
            System.out.println(AnsiColor.RED + "[!] Account not found!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        double amount = InputValidator.readPositiveAmount(sc, "Withdraw");
        String remark = InputValidator.readRemark(sc);
        acc.withdraw(amount, remark);
        pressEnter();
    }

    private static void transferMenu() {
        if (!bank.hasAnyAccount()) {
            System.out.println(AnsiColor.RED + "[!] You don't have any account yet, cannot do transfer!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        System.out.println("[+] Transfer FROM account:");
        String fromNo = InputValidator.readAccountNumber(sc);
        Account from = bank.findByAccountNumber(fromNo);

        if (from == null) {
            System.out.println(AnsiColor.RED + "[!] From-account not found!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        System.out.println("[+] Transfer TO account:" + AnsiColor.RESET);
        String toNo = InputValidator.readAccountNumber(sc);
        Account to = bank.findByAccountNumber(toNo);

        if (to == null) {
            System.out.println(AnsiColor.RED + "[!] To-account not found!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        if (from.getAccountNumber().equals(to.getAccountNumber())) {
            System.out.println(AnsiColor.RED + "[!] Cannot transfer to the same account!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        double amount = InputValidator.readPositiveAmount(sc, "Transfer");
        String remark = InputValidator.readRemark(sc);
        from.transfer(amount, to, remark);
        pressEnter();
    }

    private static void transactionHistoryMenu() {
        if (!bank.hasAnyAccount()) {
            System.out.println(AnsiColor.RED + "[!] You don't have any account yet!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        String accNo = InputValidator.readAccountNumber(sc);
        Account acc = bank.findByAccountNumber(accNo);
        if (acc == null) {
            System.out.println(AnsiColor.RED + "[!] Account not found!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        acc.displayTransactionHistory();
        pressEnter();
    }

    private static void deleteMenu() {
        if (!bank.hasAnyAccount()) {
            System.out.println(AnsiColor.RED + "[!] You don't have any account yet!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        String accNo = InputValidator.readAccountNumber(sc);
        Account acc = bank.findByAccountNumber(accNo);
        if (acc == null) {
            System.out.println(AnsiColor.RED + "[!] Account not found!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        if (acc.getBalance() != 0.0) {
            System.out.println(AnsiColor.RED + "[!] Cannot delete account. Balance must be 0!" + AnsiColor.RESET);
            pressEnter();
            return;
        }

        System.out.print(AnsiColor.YELLOW + "Are you sure you want to delete this account? (Y/N): " + AnsiColor.RESET);
        String yn = sc.nextLine().trim().toUpperCase();
        if ("Y".equals(yn)) {
            bank.deleteAccount(acc);
        } else {
            System.out.println(AnsiColor.RED +"[*] Cancelled." + AnsiColor.RESET);
        }
        pressEnter();
    }

    private static void pressEnter() {
        System.out.print("Press Enter to continue....");
        sc.nextLine();
    }
}
