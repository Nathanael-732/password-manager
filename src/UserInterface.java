import java.util.Map;
import java.util.Scanner;

public class UserInterface {

    private Scanner scanner;
    private PasswordGenerator passwordGenerator;
    private StorageManager storageManager;
    private PasswordEncryptor encryptor;

    public UserInterface(PasswordGenerator passwordGenerator, StorageManager storageManager, PasswordEncryptor encryptor) {
        this.scanner = new Scanner(System.in);
        this.passwordGenerator = passwordGenerator;
        this.storageManager = storageManager;
        this.encryptor = encryptor;
    }

    public void start() {
        while (true) {
            System.out.println("\n--- Menü ---");
            System.out.println("1. Neuen Benutzer erstellen");
            System.out.println("2. Passwort eines Benutzers anzeigen");
            System.out.println("3. Beenden");
            System.out.print("Auswahl: ");

            String auswahl = scanner.nextLine();

            switch (auswahl) {
                case "1":
                    passwortErstellen();
                    break;
                case "2":
                    passwortAnzeigen();
                    break;
                case "3":
                    System.out.println("Auf Wiedersehen!");
                    return;
                default:
                    System.out.println("Ungültige Auswahl, bitte erneut versuchen.");
            }
        }
    }

    // ---------------------------------------------------------
    // 1) GENERATE USER ID (letters + digits)
    // ---------------------------------------------------------
    private String generateUserId() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder id = new StringBuilder();

        for (int i = 0; i < 6; i++) { // ID length = 6
            int index = (int) (Math.random() * chars.length());
            id.append(chars.charAt(index));
        }

        return id.toString();
    }

    // ---------------------------------------------------------
    // 2) CREATE USER + PASSWORD
    // ---------------------------------------------------------
    private void passwortErstellen() {
        try {
            // Ask for user name
            System.out.print("Gib den Namen des Benutzers ein: ");
            String userName = scanner.nextLine();

            // Generate alphanumeric User ID
            String userId = generateUserId();

            // Generate password
            System.out.print("Gib die Länge des Passworts ein: ");
            int laenge = Integer.parseInt(scanner.nextLine());
            String passwort = passwordGenerator.generate(laenge);

            // Encrypt password
            String encrypted = encryptor.encrypt(passwort);

            // Save user
            storageManager.saveUser(userId, userName, encrypted);

            System.out.println("\nBenutzer erfolgreich erstellt!");
            System.out.println("Name: " + userName);
            System.out.println("User ID: " + userId);
            System.out.println("Verschlüsseltes Passwort: " + encrypted);

        } catch (Exception e) {
            System.out.println("Fehler beim Erstellen des Benutzers: " + e.getMessage());
        }
    }

    // ---------------------------------------------------------
    // 3) DISPLAY PASSWORD BY USER ID
    // ---------------------------------------------------------
    private void passwortAnzeigen() {
        try {
            // Ask for ID
            System.out.print("Gib die User ID ein: ");
            String userId = scanner.nextLine();

            // Load all users
            Map<String, String[]> users = storageManager.loadUsers();

            // Check if ID exists
            if (!users.containsKey(userId)) {
                System.out.println(" Kein Benutzer mit dieser ID gefunden.");
                return;
            }

            // Extract data
            String userName = users.get(userId)[0];
            String encryptedPassword = users.get(userId)[1];

            System.out.println("\nBenutzer gefunden:");
            System.out.println("Name: " + userName);
            System.out.println("Verschlüsseltes Passwort: " + encryptedPassword);

            /*// Ask if decrypt
            System.out.print("Möchtest du das Passwort entschlüsseln? (o/n): ");
            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("o")) {
                String original = encryptor.decrypt(encryptedPassword);
                System.out.println("Original Passwort: " + original);
            }*/

        } catch (Exception e) {
            System.out.println("Fehler beim Anzeigen: " + e.getMessage());
        }
    }
}