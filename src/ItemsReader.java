import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ItemsReader {
    public List<LibraryItems> readItems(String input) {
        List<LibraryItems> items = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(input))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length >= 6) {
                    int id = Integer.parseInt(parts[1]);
                    String title = parts[2];
                    String type = parts[0];
                    boolean isBorrowed = false;

                    if (parts[5].equalsIgnoreCase("borrowed")) { // checking condition
                        isBorrowed = true;
                    }

                    switch (type) {
                        case "B":
                            String author = parts[3];
                            String genre = parts[4];
                            String last_genre = parts[5];
                            items.add(new Books(id, title, type, isBorrowed, author, genre, last_genre));
                            break;
                        case "M":
                            String publisher = parts[3];
                            String category = parts[4];
                            String last_genreM = parts[5];
                            items.add(new Magazine(id, title, type, isBorrowed, publisher, category,last_genreM));
                            break;
                        case "D":
                            String director = parts[3];
                            String categoryD = parts[4];
                            String runtime = parts[5];
                            String last_genreD = parts[6];
                            items.add(new DVD(id, title, type, isBorrowed, director, categoryD, runtime,last_genreD));
                            break;
                        default: // for avoid mistake
                            break;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return items;
    }
}
