import java.time.LocalDate;
import java.time.temporal.*;

public class LibraryItem {

    private String title;
    private String id;
    private LocalDate checkedoutDate;
    private boolean checkedOut;
    private int loanPeriod;
    private LocalDate dueDate;

    public LibraryItem(String title, String id, int loanPeriod) {
        this.title = title;
        this.id = id;
        this.checkedoutDate = null;
        this.checkedOut = false;
        this.loanPeriod = loanPeriod;
        this.dueDate = null;
    }
    public String getTitle() {
        return title;
    }
    public String getId() {
        return id;
    }
    public LocalDate getCheckedOutDate() {
        return checkedoutDate;
    }
    public boolean getCheckedOut() {
        return checkedOut;
    }
    public int getLoanPeriod() {
        return loanPeriod;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDate newDueDate) {
        dueDate = newDueDate;
    }
    public void setCheckedOut(boolean newCheckedOut) {
        checkedOut = newCheckedOut;
    }
    public void setLoanPeriod(int newLoanPeriod) {
        loanPeriod = newLoanPeriod;
    }
    public void setCheckoutDate(LocalDate newCheckedoutDate) {
        checkedoutDate = newCheckedoutDate;
    }
    public void checkOut() {
        checkedOut = true;
        checkedoutDate = LocalDate.now();
        dueDate = checkedoutDate.plusDays(loanPeriod);
    }
    public double getLateFee() {
        long daysLate = ChronoUnit.DAYS.between(dueDate, LocalDate.now());
        double lateFee = daysLate * 3.50;
        return lateFee;
    }
}