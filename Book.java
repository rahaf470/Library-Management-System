package libraryapp;

public class Book extends LibraryItem {

    private static int numberOfObjects = 0;
    private String author;

    public Book() {
        super();
        this.author = "Unknown";
        numberOfObjects++;
    }

    public Book(int id, String title, int year, String author) {
        super(id, title, year);
        this.author = author;
        numberOfObjects++;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public static int getNumberOfObjects() {
        return numberOfObjects;
    }

    @Override
    public int getLoanDays() {
        return 14;
    }

    @Override
    public String toString() {
        return "Book - " + super.toString()
                + ", Author: " + author;
    }
}
