import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class StorageManager {

    private String dateiPfad;

    public StorageManager(String dateiPfad) {
        this.dateiPfad = dateiPfad;
    }

    // ---------------------------------------------------------
    // SPEICHERN: userId:userName:encryptedPassword
    // ---------------------------------------------------------
    public void saveUser(String userId, String userName, String encryptedPassword) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dateiPfad, true))) {
            writer.write(userId + ":" + userName + ":" + encryptedPassword);
            writer.newLine();
        }
    }

    // ---------------------------------------------------------
    // LADEN: Gibt Map zurück -> userId -> [userName, encryptedPassword]
    // ---------------------------------------------------------
    public Map<String, String[]> loadUsers() throws IOException {
        Map<String, String[]> users = new HashMap<>();

        File file = new File(dateiPfad);
        if (!file.exists()) {
            return users; // Leere Map, wenn Datei nicht existiert
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(dateiPfad))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");

                // Sicherheitscheck
                if (parts.length != 3) {
                    continue; // Zeile ignorieren, falls fehlerhaft
                }

                String userId = parts[0];
                String userName = parts[1];
                String encryptedPassword = parts[2];

                users.put(userId, new String[]{userName, encryptedPassword});
            }
        }

        return users;
    }
}