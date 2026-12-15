
package libraryapp;

public class Librarian extends Person {

    private String department;

    public Librarian() {
        super();
        department = "Unknown";
    }

    public Librarian(String name, String id, String email,
                     String phone, String department) {
        super(name, id, email, phone);
        setDepartment(department);
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }
        this.department = department;
    }

    @Override
    public String toString() {
        return super.toString() + ", Department: " + department;
    }
}
