import java.util.Random;
import java.util.Scanner;

public class PasswordGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password length: ");
        int length = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Include uppercase letters? (y/n): ");
        boolean includeUpper = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Include lowercase letters? (y/n): ");
        boolean includeLower = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Include numbers? (y/n): ");
        boolean includeNumbers = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Include special characters? (y/n): ");
        boolean includeSpecial = sc.nextLine().equalsIgnoreCase("y");

        String password = generatePassword(length, includeUpper, includeLower, includeNumbers, includeSpecial);
        System.out.println("Generated Password: " + password);

        sc.close();
    }

    public static String generatePassword(int length, boolean upper, boolean lower, boolean numbers, boolean special) {
        String upperCase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowerCase = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String specialChars = "!@#$%^&*()-_=+[]{}|;:,.<>?/";

        StringBuilder characterPool = new StringBuilder();
        if (upper) characterPool.append(upperCase);
        if (lower) characterPool.append(lowerCase);
        if (numbers) characterPool.append(digits);
        if (special) characterPool.append(specialChars);

        if (characterPool.length() == 0) {
            return "Error: No character sets selected!";
        }

        Random random = new Random();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characterPool.length());
            password.append(characterPool.charAt(index));
        }

        return password.toString();
    }
}
