import java.time.LocalDate;

public class SavingAccount extends AbstractAccount {
    private final double rate;

    public SavingAccount(String accountNumber, String userName, LocalDate dob, Gender gender, String phoneNumber) {
        super(accountNumber, userName, dob, gender, phoneNumber);
        this.rate = 0.05;
    }

    public double getRate() { return rate; }

    @Override
    public void displayAccountInfo() {
        System.out.println(AnsiColor.PURPLE + ">>>>>>>>>>>>>>>>>>> Savings Account <<<<<<<<<<<<<<<<<<<" + AnsiColor.RESET);
        System.out.println("Account Type   : Savings Account");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("User Name      : " + userName);
        System.out.println("Date of Birth  : " + dateOfBirth);
        System.out.println("Gender         : " + gender);
        System.out.println("Phone Number   : " + phoneNumber);
        System.out.printf ("Balance        : $%.2f%n", balance);
        System.out.printf ("Rate           : %.2f%n", rate);
        System.out.println(AnsiColor.PURPLE +"=======================================================" + AnsiColor.RESET);
    }

    @Override
    protected String getAccountTypeName() {
        return "Savings Account";
    }
}
