import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CommandsReader {

    private LibrarySystem librarySystem; // call

    public CommandsReader(LibrarySystem librarySystem) {
        this.librarySystem = librarySystem;
    }

    public void processCommands(String input) {
        try (BufferedReader br = new BufferedReader(new FileReader(input))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                String command = parts[0];

                switch (command) {
                    case "borrow":
                        int userId = Integer.parseInt(parts[1]);
                        int itemId = Integer.parseInt(parts[2]);
                        String date = parts[3];
                        librarySystem.borrowItem(userId, itemId, date);
                        break;
                    case "return":
                        userId = Integer.parseInt(parts[1]);
                        itemId = Integer.parseInt(parts[2]);
                        librarySystem.returnItem(userId, itemId);
                        break;
                    case "pay":
                        userId = Integer.parseInt(parts[1]);
                        librarySystem.payPenalty(userId);
                        break;
                    case "displayUsers":
                        librarySystem.displayUsers();
                        break;
                    case "displayItems":
                        librarySystem.displayItems();
                        break;
                    default:
                        System.out.println("Unknown command: " + command);
                        break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}