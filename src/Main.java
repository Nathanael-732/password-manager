public class Main {
    public static void main(String[] args) {
        try {
            // Master-Passwort für AES-256 (kannst du später dynamisch machen)
            String masterPassword = "MeinMasterPasswort123";

            // Erzeuge die benötigten Objekte
            PasswordGenerator passwordGenerator = new PasswordGenerator();
            StorageManager storageManager = new StorageManager("passwoerter.txt");
            PasswordEncryptor encryptor = new PasswordEncryptor(masterPassword);

            // Benutzeroberfläche starten
            UserInterface ui = new UserInterface(passwordGenerator, storageManager, encryptor);
            ui.start();

        } catch (Exception e) {
            System.out.println("Fehler im Programm: " + e.getMessage());
            e.printStackTrace();
        }
    }
}