package libraryapp;

public class Magazine extends LibraryItem {

    private int issueNumber;
    private String publisher;
    private static int count = 0;

    public Magazine() {
        super();
        count++;
    }

    public Magazine(int id, String title, int year, int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
        count++;
    }

    public int getIssueNumber() { return issueNumber; }
    public void setIssueNumber(int issueNumber) { this.issueNumber = issueNumber; }

    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }

    public static int getNumberOfObjects() {
        return count;
    }

    @Override
    public int getLoanDays() {
        return 7;
    }

    @Override
    public String toString() {
        return "Magazine - " + super.toString()
             + ", Issue: " + issueNumber + ", Publisher: " + publisher;
    }
}
