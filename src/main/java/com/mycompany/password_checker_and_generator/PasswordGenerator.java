import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;

    //by Rania Ahmed
    public class PasswordGenerator 
{
     public static String generatePassword(int length) {
     if (length < 8) {
            return "Password length must be at least 8";
        }
     if (length > 12){
            return "Password length must be between 8 and 12";
        }

        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String symbols = "!@#$%^&*()-_=+<>?";

        SecureRandom random = new SecureRandom();

        
        ArrayList<Character> password = new ArrayList<>();
        password.add(upper.charAt(random.nextInt(upper.length())));
        password.add(lower.charAt(random.nextInt(lower.length())));
        password.add(digits.charAt(random.nextInt(digits.length())));
        password.add(symbols.charAt(random.nextInt(symbols.length())));

       
        String all = upper + lower + digits + symbols;
        for (int i = 4; i < length; i++) {
            password.add(all.charAt(random.nextInt(all.length())));
        }

       
        Collections.shuffle(password, random);

       
        StringBuilder sb = new StringBuilder();
        for (char c : password) sb.append(c);

        return sb.toString();
     }
}