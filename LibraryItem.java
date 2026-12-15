
package libraryapp;

public abstract class LibraryItem implements Borrowable {

    private int id;
    private String title;
    private int year;
    private boolean available;

    public LibraryItem() {
        this.available = true;
    }

    public LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.available = true;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public void borrowItem() {
        if (available) {
            available = false;
        }
    }

    public void returnItem() {
        available = true;
    }

    public abstract int getLoanDays();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof LibraryItem)) return false;

        LibraryItem other = (LibraryItem) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Title: " + title
             + ", Year: " + year
             + ", Available: " + available;
    }
}
