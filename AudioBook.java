package libraryapp;

public class AudioBook extends LibraryItem {

    private String narrator;
    private int duration;
    private static int numberOfObjects = 0;

    public AudioBook() {
        super();
        numberOfObjects++;
    }

    public AudioBook(int id, String title, int year,
            String narrator, int duration) {

        super(id, title, year);
        this.narrator = narrator;
        this.duration = duration;
        numberOfObjects++;
    }

    public String getNarrator() {
        return narrator;
    }

    public void setNarrator(String narrator) {
        this.narrator = narrator;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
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
        return "AudioBook - " + super.toString()
                + ", Narrator: " + narrator
                + ", Duration: " + duration + " min";
    }
}