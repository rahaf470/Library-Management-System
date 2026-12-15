package libraryapp;

public class DVD extends LibraryItem {

    private int duration;
    private String director;
    private static int count = 0;

    public DVD() {
        super();
        count++;
    }

    public DVD(int id, String title, int year, int duration, String director) {
        super(id, title, year);
        this.duration = duration;
        this.director = director;
        count++;
    }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public static int getNumberOfObjects() {
        return count;
    }

    @Override
    public int getLoanDays() {
        return 3;
    }

    @Override
    public String toString() {
        return "DVD - " + super.toString()
             + ", Duration: " + duration + " min, Director: " + director;
    }
}
