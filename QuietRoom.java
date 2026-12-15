
package libraryapp;

public class QuietRoom {

    private int roomNumber;
    private int capacity;
    private boolean available;
    private Member member;

    public QuietRoom() {
        this.available = true;
    }

    public QuietRoom(int roomNumber, int capacity) {
        this.roomNumber = roomNumber;
        this.capacity = capacity;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isAvailable() {
        return available;
    }

    public Member getMember() {
        return member;
    }

    public void bookRoom(Member member) {
        if (available && member != null) {
            this.member = member;
            available = false;
        }
    }

    public void releaseRoom() {
        if (!available) {
            member = null;
            available = true;
        }
    }

    @Override
    public String toString() {
        return "Room Number: " + roomNumber
                + ", Capacity: " + capacity
                + ", Available: " + available;
    }
}

