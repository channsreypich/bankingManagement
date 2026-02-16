import java.time.LocalDate;

public class CheckingAccount extends AbstractAccount {
    public CheckingAccount(String accountNumber, String userName, LocalDate dob, Gender gender, String phoneNumber) {
        super(accountNumber, userName, dob, gender, phoneNumber);
    }

    @Override
    public void displayAccountInfo() {
        System.out.println(AnsiColor.PURPLE + ">>>>>>>>>>>>>>>>>>> Checking Account <<<<<<<<<<<<<<<<<<<" + AnsiColor.RESET);
        System.out.println("Account Type   : Checking Account");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("User Name      : " + userName);
        System.out.println("Date of Birth  : " + dateOfBirth);
        System.out.println("Gender         : " + gender);
        System.out.println("Phone Number   : " + phoneNumber);
        System.out.printf ("Balance        : $%.2f%n", balance);
        System.out.println(AnsiColor.PURPLE + "========================================================" + AnsiColor.RESET);
    }

    @Override
    protected String getAccountTypeName() {
        return "Checking Account";
    }
}
