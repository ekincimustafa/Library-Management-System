import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class UsersReader {
    public List<Users> readUsers(String input) {
        List<Users> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(input))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length >= 5) {
                    int id = Integer.parseInt(parts[2]);
                    String name = parts[1];
                    String phone = parts[3];
                    String type = parts[0];

                    switch (type) {
                        case "S":
                            String departmentS = parts[4];
                            String facultyS = parts[5];
                            String grade = parts[6];
                            users.add(new Student(id, name, phone, facultyS, departmentS, grade));
                            break;
                        case "A":
                            String departmentA= parts[4];
                            String facultyA = parts[5];
                            String title = parts[6];
                            users.add(new AcademicMembers(id, name, phone,facultyA, departmentA, title));
                            break;
                        case "G":
                            String occupation = parts[4];
                            users.add(new Guest(id, name, phone, occupation));
                            break;
                        default:  // for avoid mistake
                            users.add(new Users(id, name, phone));
                            break;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }
}
