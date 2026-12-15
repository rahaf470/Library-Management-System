
package libraryapp;

import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Library {

    private String name;
    private ArrayList<LibraryItem> items = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();
    private ArrayList<Loan> loans = new ArrayList<>();
    private ArrayList<QuietRoom> rooms = new ArrayList<>();

    public Library() {
        this("Taibah Library");
    }

    public Library(String name) {
        this.name = name;
        rooms.add(new QuietRoom(1, 4));
        rooms.add(new QuietRoom(2, 6));
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ArrayList<LibraryItem> getItems() { return items; }
    public ArrayList<QuietRoom> getRooms() { return rooms; }

    public boolean addItem(LibraryItem item) {
        return item != null && !isDuplicate(item) && items.add(item);
    }

    public boolean removeItem(int id) {
        return items.remove(findItemById(id));
    }

    public LibraryItem findItemById(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) return item;
        }
        return null;
    }

    public boolean addMember(Member member) {
        return member != null
                && findMemberById(member.getId()) == null
                && members.add(member);
    }

    public Member findMemberById(String id) {
        for (Member member : members) {
            if (member.getId().equals(id)) return member;
        }
        return null;
    }

    public boolean removeMember(String id) {
        Member member = findMemberById(id);

        if (member == null) return false;

        for (Loan loan : loans) {
            if (loan.getMember() == member) {
                throw new IllegalArgumentException(
                        "Member has an active loan.");
            }
        }

        for (QuietRoom room : rooms) {
            if (room.getMember() == member) {
                throw new IllegalArgumentException(
                        "Member has a booked room.");
            }
        }

        return members.remove(member);
    }

    public boolean isDuplicate(LibraryItem item) {
        return items.contains(item);
    }

    public boolean compareItems(LibraryItem a, LibraryItem b) {
        return a.equals(b);
    }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public Loan borrowItem(String memberId, int itemId) {
        Member member = findMemberById(memberId);
        LibraryItem item = findItemById(itemId);

        if (member == null || item == null)
            throw new IllegalArgumentException("Member or item not found.");

        if (!item.isAvailable())
            throw new IllegalArgumentException("Item is already borrowed.");

        int loanId = 1;
        for (Loan loan : loans) {
            loanId = Math.max(loanId, loan.getLoanId() + 1);
        }

        Loan loan = new Loan(loanId, item, member);
        addLoan(loan);
        return loan;
    }

    public boolean returnItem(String memberId, int itemId) {
        for (Loan loan : loans) {
            if (loan.getMember().getId().equals(memberId)
                    && loan.getItem().getId() == itemId) {
                loan.returnItem();
                loans.remove(loan);
                return true;
            }
        }
        return false;
    }

    public void manageRoom(QuietRoom room, String id, boolean book) {
        Member member = findMemberById(id);

        if (room == null || member == null)
            throw new IllegalArgumentException(
                    "Select a room and enter a valid member ID.");

        if (book) {
            if (!room.isAvailable())
                throw new IllegalArgumentException("Room is already booked.");

            room.bookRoom(member);
        } else {
            if (room.isAvailable())
                throw new IllegalArgumentException("Room is not booked.");

            if (room.getMember() != member)
                throw new IllegalArgumentException(
                        "Room is booked by another member.");

            room.releaseRoom();
        }
    }

    public void loadItems(String filePath) {
        try (Scanner input = new Scanner(new File(filePath))) {
            while (input.hasNextLine()) {
                addItem(parseItemLine(input.nextLine()));
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filePath);
        }
    }

    public void loadMembers(String filePath) {
        try (Scanner input = new Scanner(new File(filePath))) {
            while (input.hasNextLine()) {
                String[] p = input.nextLine().split(",");

                if (p.length == 5) {
                    addMember(new Member(p[0].trim(), p[1].trim(),
                            p[2].trim(), p[3].trim(),
                            Integer.parseInt(p[4].trim())));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filePath);
        } catch (NumberFormatException e) {
            System.out.println("Invalid member data.");
        }
    }

    private LibraryItem parseItemLine(String line) {
        String[] p = line.split(",");

        if (p.length < 5) return null;

        try {
            String type = p[0].trim().toUpperCase();
            int id = Integer.parseInt(p[1].trim());
            String title = p[2].trim();
            int year = Integer.parseInt(p[3].trim());
            String extra = p[4].trim();

            if (type.equals("BOOK"))
                return new Book(id, title, year, extra);

            if (type.equals("EBOOK") && p.length >= 6) {
                double size = Double.parseDouble(p[5].trim());

                if (Double.isFinite(size) && size > 0)
                    return new EBook(id, title, year, extra, size);
            }

            if (type.equals("AUDIOBOOK") && p.length >= 6) {
                int duration = Integer.parseInt(p[5].trim());

                if (duration > 0)
                    return new AudioBook(id, title, year, extra, duration);
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid item data: " + line);
        }

        return null;
    }

    @Override
    public String toString() {
        return "Library: " + name + " (" + items.size()
                + " items, " + members.size() + " members)";
    }
}
