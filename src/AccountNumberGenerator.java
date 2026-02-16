import java.util.Random;

public class AccountNumberGenerator {
    private static final Random RND = new Random();

    public static String generate9Digits(Bank bank) {
        while (true) {
            int n1 = 100 + RND.nextInt(900);
            int n2 = 100 + RND.nextInt(900);
            int n3 = 100 + RND.nextInt(900);
            String acc = n1 + " " + n2 + " " + n3;

            if (bank == null || bank.findByAccountNumber(acc) == null) {
                return acc;
            }
        }
    }
}
