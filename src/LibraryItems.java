public class LibraryItems {

    private int id;
    private String title;
    private String type;
    private boolean isBorrowed;
    private String borrowDate;
    private String dueDate;
    private boolean isOverdue;
    private Users borrowedBy;
    private boolean penaltyAdded = false;
    private String last_genre;

    public boolean isPenaltyAdded() {
        return penaltyAdded;
    }

    public void setPenaltyAdded(boolean penaltyAdded) {
        this.penaltyAdded = penaltyAdded;
    }

    public LibraryItems(int id, String title, String type, boolean isBorrowed,String last_genre) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.isBorrowed = isBorrowed;
        this.last_genre = last_genre;
    }

    public Users getBorrowedBy() {
        return borrowedBy;
    }

    public void setBorrowedBy(Users borrowedBy) {
        this.borrowedBy = borrowedBy;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(String borrowDate) {
        this.borrowDate = borrowDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isOverdue() {
        return isOverdue;
    }

    public void setOverdue(boolean overdue) {
        isOverdue = overdue;
    }

    public String getLast_genre() {
        return last_genre;
    }

    public void setLast_genre(String last_genre) {
        this.last_genre = last_genre;
    }
}

class Books extends LibraryItems {

    private String author;
    private String genre;  // kind of books

    public Books(int id, String title, String type, boolean isBorrowed, String author, String genre, String last_genre) {
        super(id, title, type, isBorrowed, last_genre);
        this.author = author;
        this.genre = genre;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }
}

class DVD extends LibraryItems {
    private String director;
    private String category;
    private String runtime;   // time in minutes

    public DVD(int id, String title, String type, boolean isBorrowed, String director, String category, String runtime,String last_genre) {
        super(id, title, type, isBorrowed, last_genre);
        this.director = director;
        this.category = category;
        this.runtime = runtime;
    }

    public String getDirector() {
        return director;
    }

    public String getCategory() {
        return category;
    }

    public String getRuntime() {
        return runtime;
    }
}

class Magazine extends LibraryItems {
    private String publisher;
    private String category;

    public Magazine(int id, String title, String type, boolean isBorrowed, String publisher, String category,String last_genre) {
        super(id, title, type, isBorrowed, last_genre);
        this.publisher = publisher;
        this.category = category;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getCategory() {
        return category;
    }
}