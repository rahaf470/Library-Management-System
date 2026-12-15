package libraryapp;

public class Member extends Person {

    private int memberId;
    private static int numberOfObjects = 0;

    public Member() {
        numberOfObjects++;
    }

    public Member(String name, String id, String email,
                  String phone, int memberId) {

        super(name, id, email, phone);
        this.memberId = memberId;
        numberOfObjects++;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public static int getNumberOfObjects() {
        return numberOfObjects;
    }

    @Override
    public String toString() {
        return super.toString() + ", Member ID: " + memberId;
    }
}
