package libraryapp;

public class EBook extends LibraryItem {

    private String fileFormat;
    private double fileSize;
    private static int numberOfObjects = 0;

    public EBook() {
        super();
        numberOfObjects++;
    }

    public EBook(int id, String title, int year,
            String fileFormat, double fileSize) {

        super(id, title, year);
        this.fileFormat = fileFormat;
        this.fileSize = fileSize;
        numberOfObjects++;
    }

    public String getFileFormat() {
        return fileFormat;
    }

    public void setFileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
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
        return "EBook - " + super.toString()
                + ", Format: " + fileFormat
                + ", Size: " + fileSize + " MB";
    }
}