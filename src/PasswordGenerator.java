import java.security.SecureRandom;

public class PasswordGenerator {
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_+=";
    private SecureRandom random = new SecureRandom();

    public String generate(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Die länge des Passworts muss positiv sein.");
        }
        StringBuilder password = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(CHARACTERS.length());
            password.append(CHARACTERS.charAt(index));
        }
        return password.toString();
    }

    /*  Beispiel für die Verwendung des Passwortgenerators
    public static void main(String[] args) {
     PasswordGenerator generator = new PasswordGenerator();
        String password = generator.generate(12); // Generiert ein Passwort mit 12 Zeichen
        System.out.println("Generiertes Passwort : " + password);
    } */
}