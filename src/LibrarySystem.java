import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

class LibrarySystem {
    List<Users> users;
    List<LibraryItems> items;
    List<String> outputLines;

    public LibrarySystem(List<Users> users, List<LibraryItems> items) {
        this.users = users;
        this.items = items;
        this.outputLines = new ArrayList<>();
    }

    public boolean canBorrow(Users users, LibraryItems item) {

        if (item.isBorrowed()) {
            // Overdue kontrolü ekleniyor
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate currentDate = LocalDate.now();

            String dueDateStr = item.getDueDate();
            if (dueDateStr != null && !dueDateStr.isEmpty()) {
                LocalDate dueDate = LocalDate.parse(dueDateStr, formatter);
                long daysOverdue = ChronoUnit.DAYS.between(dueDate, currentDate);
                if (daysOverdue > 0) {
                    // Kitap overdue olmuşsa, ödünç alınabilir
                    item.setOverdue(true);
                    item.setBorrowed(false); // Kitap artık ödünç alınabilir
                } else {
                    outputLines.add(users.getName() + " cannot borrow " + item.getTitle() + ", it is not available!");
                    return false;
                }
            } else {
                outputLines.add(users.getName() + " cannot borrow " + item.getTitle() + ", it is not available!");
                return false;
            }
        }
        if (users.getPenalty() >= 6) {
            outputLines.add(users.getName() + " cannot borrow " + item.getTitle() + ", you must first pay the penalty amount! " + (int) users.getPenalty() + "$");
            return false;
        }
        if (users instanceof Student) {
            Student student = (Student) users;
            if (student.getBorrowedItems().size() >= 5) {
                outputLines.add(users.getName() + " cannot borrow " + item.getTitle() + ", since the borrow limit has been reached!");
                return false;
            }
            if (item.getLast_genre().equals("reference")) {
                outputLines.add(users.getName() + " cannot borrow " + item.getLast_genre() +  " item!");
                return false;
            }
        } else if (users instanceof AcademicMembers) {
            AcademicMembers academicMember = (AcademicMembers) users;
            if (academicMember.getBorrowedItems().size() >= 3) {
                outputLines.add(users.getName() + " cannot borrow " + item.getTitle() + ", since the borrow limit has been reached!");
                return false;
            }
        } else if (users instanceof Guest) {
            Guest guest = (Guest) users;
            if (guest.getBorrowedItems().size() >= 1) {
                outputLines.add(users.getName() + " cannot borrow " + item.getTitle() + ", since the borrow limit has been reached!");
                return false;
            }
            if (item.getLast_genre().equals("rare") || item.getLast_genre().equals("limited")) {
                outputLines.add(users.getName() + " cannot borrow " + item.getTitle() + ", it is a restricted item!");
                return false;
            }
        }
        return true;
    }

    public void borrowItem(int userId, int itemId, String borrowDate) {
        Users users = findUserById(userId);
        LibraryItems item = findItemById(itemId);
        if (users == null || item == null) {
            return;
        }

        checkOverdueItems(users);  // First, overdue checks should be made and the penalty should be updated.

        if (users.getPenalty() >= 6) {   // Then a penalty check is carried out.
            outputLines.add(users.getName() + " cannot borrow " + item.getTitle() + ", you must first pay the penalty amount! " + (int) users.getPenalty() + "$");
            return;
        }

        if (canBorrow(users, item)) {
            users.borrowItem(item);
            item.setBorrowed(true);
            item.setBorrowedBy(users);
            item.setBorrowDate(borrowDate);
            item.setDueDate(calculateDueDate(users, borrowDate));
            outputLines.add(users.getName() + " successfully borrowed! " + item.getTitle());
        }
    }

    public void returnItem(int userId, int itemId) {
        Users users = findUserById(userId);
        LibraryItems item = findItemById(itemId);
        if (users != null && item != null) {
            users.returnItem(item);
            item.setBorrowed(false);
            outputLines.add(users.getName() + " successfully returned " + item.getTitle());
        }
    }

    public void displayUsers() {
        outputLines.add("");
        users.sort(Comparator.comparingInt(Users::getId));
        outputLines.add("");
        for (Users users : this.users) {
            outputLines.add("------ User Information for " + users.getId() + " ------");
            if (users instanceof Student) {
                Student student = (Student) users;
                outputLines.add("Name: " + users.getName() + " Phone: " + users.getPhoneNumber());
                outputLines.add("Faculty: " + student.getFaculty() + " Department: " + student.getDepartment() + " Grade: " + student.getGrade() + "th");
            } else if (users instanceof AcademicMembers) {
                AcademicMembers academicMember = (AcademicMembers) users;
                outputLines.add("Name: " + ((AcademicMembers) users).getTitle()+ " " + users.getName() + " Phone: " + users.getPhoneNumber());
                outputLines.add("Faculty: " + academicMember.getFaculty() + " Department: " + academicMember.getDepartment());
            } else if (users instanceof Guest) {
                Guest guest = (Guest) users;
                outputLines.add("Name: " + users.getName() + " Phone: " + users.getPhoneNumber());
                outputLines.add("Occupation: " + guest.getOccupation());
            }
            outputLines.add("");
        }
        outputLines.add("");
    }

    public void displayItems() {
        items.sort(Comparator.comparingInt(LibraryItems::getId));
        for (LibraryItems item : items) {
            outputLines.add("------ Item Information for " + item.getId() + " ------");
            String line = "ID: " + item.getId() + " Name: " + item.getTitle() + " Status: " + (item.isBorrowed() ? "Borrowed" : "Available");

            if (item.isBorrowed()) {
                line += " Borrowed Date: " + item.getBorrowDate() + " Borrowed by: " + item.getBorrowedBy().getName();
            }
            outputLines.add(line);

            if (item instanceof Books) {
                Books book = (Books) item;
                outputLines.add("Author: " + book.getAuthor() + " Genre: " + book.getGenre());
            } else if (item instanceof Magazine) {
                Magazine magazine = (Magazine) item;
                outputLines.add("Publisher: " + magazine.getPublisher() + " Category: " + magazine.getCategory());
            } else if (item instanceof DVD) {
                DVD dvd = (DVD) item;
                outputLines.add("Director: " + dvd.getDirector() + " Category: " + dvd.getCategory() + " Runtime: " + dvd.getRuntime());
            }
            outputLines.add("");
        }
    }

    public void payPenalty(int userId) {
        Users users = findUserById(userId);
        if (users != null) {
            users.setPenalty(0);
            outputLines.add(users.getName() + " has paid penalty");
        }
    }

    Users findUserById(int userId) {
        for (Users users : this.users) {
            if (users.getId() == userId) {
                return users;
            }
        }
        return null;
    }

    LibraryItems findItemById(int itemId) {
        for (LibraryItems item : items) {
            if (item.getId() == itemId) {
                return item;
            }
        }
        return null;
    }

    public List<String> getOutputLines() {
        return outputLines;
    }

    public String calculateDueDate(Users users, String borrowDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate date = LocalDate.parse(borrowDate, formatter);
        if (users instanceof Student) {
            date = date.plusDays(30);
        } else if (users instanceof AcademicMembers) {
            date = date.plusDays(15);
        } else if (users instanceof Guest) {
            date = date.plusDays(7);
        }
        return date.format(formatter);
    }

    public void checkOverdueItems(Users users) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate currentDate = LocalDate.now();

        for (LibraryItems item : users.getBorrowedItems()) {
            String dueDateStr = item.getDueDate();
            if (dueDateStr != null && !dueDateStr.isEmpty()) {
                LocalDate dueDate = LocalDate.parse(dueDateStr, formatter);
                // We receive the day difference, but we only use it to check whether it is overdue.
                long daysOverdue = ChronoUnit.DAYS.between(dueDate, currentDate);
                if (daysOverdue > 0 && !item.isPenaltyAdded()) {
                    // There is a flat $2 penalty for each overdue book.
                    users.setPenalty((int) (users.getPenalty() + 2));
                    item.setPenaltyAdded(true); // We tick that we have added a penalty for this book.
                    item.setOverdue(true);
                }
            }
        }
    }
}