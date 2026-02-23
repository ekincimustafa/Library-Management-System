import java.util.ArrayList;
import java.util.List;

public class Users {
    private int id;
    private String name;
    private String phoneNumber;
    private int penalty;
    List<LibraryItems> borrowedItems;
    private String userType;

    public Users(int id, String name, String phoneNumber, int penalty) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.penalty = 0;
        this.borrowedItems = new ArrayList<>();
        this.userType = userType;
    }

    public Users(int id, String name, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.borrowedItems = new ArrayList<>();
        this.userType = userType;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getPenalty() {
        return penalty;
    }

    public String getUserType() {
        return userType;
    }

    public void setPenalty(int penalty) {
        this.penalty = penalty;
    }

    public List<LibraryItems> getBorrowedItems() {
        return borrowedItems;
    }

    public void borrowItem(LibraryItems item) {
        borrowedItems.add(item);
    }

    public void returnItem(LibraryItems item) {
        borrowedItems.remove(item);
    }
}

class Student extends Users {
    private String faculty;
    private String department;
    private String  grade;

    public Student(int id, String name, String phoneNumber, double penalty, String faculty, String department, String grade) {
        super(id, name, phoneNumber, (int) penalty);
        this.faculty = faculty;
        this.department = department;
        this.grade = grade;
    }

    public Student(int id, String name, String phoneNumber, String faculty, String department, String grade) {
        super(id, name, phoneNumber);
        this.faculty = faculty;
        this.department = department;
        this.grade = grade;
    }

    public String getFaculty() {
        return faculty;
    }

    public String getDepartment() {
        return department;
    }

    public String getGrade() {
        return grade;
    }
}

class AcademicMembers extends Users {
    private String faculty;
    private String department;
    private String title;  // ünvan

    public AcademicMembers(int id, String name, String phoneNumber, double penalty, String faculty, String department, String title) {
        super(id, name, phoneNumber, (int) penalty);
        this.faculty = faculty;
        this.department = department;
        this.title = title;
    }

    public AcademicMembers(int id, String name, String phoneNumber, String faculty, String department, String title) {
        super(id, name, phoneNumber);
        this.faculty = faculty;
        this.department = department;
        this.title = title;
    }

    public String getFaculty() {
        return faculty;
    }

    public String getDepartment() {
        return department;
    }

    public String getTitle() {
        return title;
    }
}

class Guest extends Users {
    private String occupation;

    public Guest(int id, String name, String phoneNumber, double penalty, String occupation) {
        super(id, name, phoneNumber, (int) penalty);
        this.occupation = occupation;
    }

    public Guest(int id, String name, String phoneNumber, String occupation) {
        super(id, name, phoneNumber);
        this.occupation = occupation;
    }

    public String getOccupation() {
        return occupation;
    }
}
