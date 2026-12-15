
package libraryapp;

import java.time.LocalDate;

public class Loan {

    private int loanId;
    private LibraryItem item;
    private Member member;
    private LocalDate dueDate;

    public Loan() {
    }

    public Loan(int loanId, LibraryItem item, Member member) {
        this.loanId = loanId;
        this.item = item;
        this.member = member;
        dueDate = LocalDate.now().plusDays(item.getLoanDays());
        item.borrowItem();
    }

    public int getLoanId() {
        return loanId;
    }

    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    public LibraryItem getItem() {
        return item;
    }

    public void setItem(LibraryItem item) {
        this.item = item;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isOverdue() {
        return LocalDate.now().isAfter(dueDate);
    }

    public void returnItem() {
        item.returnItem();
    }

    @Override
    public String toString() {
        return "Loan ID: " + loanId
                + ", Item: " + item.getTitle()
                + ", Member: " + member.getName()
                + ", Due Date: " + dueDate;
    }
}
