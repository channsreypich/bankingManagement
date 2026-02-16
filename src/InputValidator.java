import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;
import java.util.regex.Pattern;

public class InputValidator {

    private static final Pattern USERNAME = Pattern.compile("^[A-Za-z][A-Za-z ]{2,29}$");

    private static final Pattern PHONE = Pattern.compile("^0\\d{8,9}$");

    private static final Pattern DOB_PATTERN = Pattern.compile("^\\d{2}-\\d{2}-\\d{4}$");

    private static final Pattern INT_PATTERN = Pattern.compile("^\\d+$");

    private static final Pattern AMOUNT_PATTERN = Pattern.compile("^\\d+(\\.\\d+)?$");

    private static final Pattern ACCOUNT_NO_PATTERN = Pattern.compile("^\\d{3}\\s\\d{3}\\s\\d{3}$");

    public static String readUsername(Scanner sc) {
        while (true) {
            System.out.print("[+] Please enter your username: ");
            String s = sc.nextLine().trim();
            if (USERNAME.matcher(s).matches()) return s;
            System.out.println(AnsiColor.RED + "[!] Invalid username! Please enter letter only for username." + AnsiColor.RESET);
        }
    }

    public static LocalDate readDobAgeOver16(Scanner sc) {
        while (true) {
            System.out.print("[+] Please enter your dateOfBirth (DD-MM-YYYY): ");
            String input = sc.nextLine().trim();

            // 1) Validate format dd-mm-yyyy
            if (!DOB_PATTERN.matcher(input).matches()) {
                System.out.println(AnsiColor.RED + "[!] Invalid format! Must be DD-MM-YYYY." + AnsiColor.RESET);
                continue;
            }

            // 2) Split
            String[] p = input.split("-");
            int day = toInt(p[0]);
            int month = toInt(p[1]);
            int year = toInt(p[2]);

            // 3) Validate year
            int currentYear = LocalDate.now().getYear();
            if (year < 1900 || year > currentYear) {
                System.out.println(AnsiColor.RED + "[!] Invalid year! Year must be between 1900 and " + currentYear + "." + AnsiColor.RESET);
                continue;
            }

            // 4) Validate month
            if (month < 1 || month > 12) {
                System.out.println(AnsiColor.RED + "[!] Invalid month! Month must be between 1 and 12!" + AnsiColor.RESET);
                continue;
            }

            // 5) Validate day
            int maxDay = getDaysInMonth(month, year);
            if (day < 1 || day > maxDay) {
                System.out.println(AnsiColor.RED + "[!] Invalid day for month! This month has only " + maxDay + " days." + AnsiColor.RESET);
                continue;
            }

            // 6) Validate year for greater than 16
            LocalDate dob = LocalDate.of(year, month, day);
            int age = Period.between(dob, LocalDate.now()).getYears();
            if (age <= 16) {
                System.out.println(AnsiColor.RED + "[!] Age must be over 16 years old to create bank account!" + AnsiColor.RESET);
                continue;
            }

            return dob;
        }
    }

    public static Gender readGender(Scanner sc) {
        while (true) {
            System.out.println("[+] Please choose your gender (Male/Female)");
            System.out.println("1. Male");
            System.out.println("2. Female");
            System.out.print("=> Enter your choice: ");
            String s = sc.nextLine().trim();

            if ("1".equals(s)) return Gender.MALE;
            if ("2".equals(s)) return Gender.FEMALE;

            System.out.println(AnsiColor.RED + "[!] Invalid Input! Please Select Again 1-2!" + AnsiColor.RESET);
        }
    }

    public static String readPhone(Scanner sc) {
        while (true) {
            System.out.print("[+] Please enter your phone number: ");
            String s = sc.nextLine().trim();
            if (PHONE.matcher(s).matches()) return s;
            System.out.println(AnsiColor.RED + "[!] Phone number is invalid! It must start with 0 and be 9-10 digits!" + AnsiColor.RESET);
        }
    }

    public static double readPositiveAmount(Scanner sc, String label) {
        while (true) {
            System.out.print("=> Input " + label + " Amount : $");
            String s = sc.nextLine().trim();

            if (!AMOUNT_PATTERN.matcher(s).matches()) {
                System.out.println(AnsiColor.RED + "[!] Invalid amount format!" + AnsiColor.RESET);
                continue;
            }
            double v = Double.parseDouble(s);

            if (v <= 0) {
                System.out.println(AnsiColor.RED + "[!] Amount must be positive!" + AnsiColor.RESET);
                continue;
            }
            return v;
        }
    }


    public static String readRemark(Scanner sc) {
        System.out.print("=> Enter Remark (Enter to Skip): ");
        return sc.nextLine();
    }

    public static int readMenuChoice(Scanner sc, int min, int max) {
        while (true) {
            System.out.print("=> Option: ");
            String s = sc.nextLine().trim();

            if (!INT_PATTERN.matcher(s).matches()) {
                System.out.println(AnsiColor.RED + "[!] Invalid Option! Please Choose From " + min + "-" + max + "!" + AnsiColor.RESET);
                continue;
            }

            int x = toInt(s);
            if (x >= min && x <= max) return x;

            System.out.println(AnsiColor.RED + "[!] Invalid Option! Please Choose From " + min + "-" + max + "!" + AnsiColor.RESET);
        }
    }

    public static String readAccountNumber(Scanner sc) {
        while (true) {
            System.out.print("[+] Enter account number (format: 123 456 789): ");
            String s = sc.nextLine().trim();

            if (ACCOUNT_NO_PATTERN.matcher(s).matches()) return s;
            System.out.println(AnsiColor.RED + "[!] Invalid account number format! Example: 123 456 789" + AnsiColor.RESET);
        }
    }

    private static int toInt(String s) {
        int value = 0;
        for (int i = 0; i < s.length(); i++) {
            value = value * 10 + (s.charAt(i) - '0');
        }
        return value;
    }

    private static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                return 0;
        }
    }

    private static boolean isLeapYear(int year) {
        if (year % 400 == 0) return true;
        if (year % 100 == 0) return false;
        return year % 4 == 0;
    }
}
