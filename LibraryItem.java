import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LibraryItem {

    private String title;
    private String id;
    private LocalDate checkedoutDate;
    private boolean checkedOut;
    private int loanPeriod;
    private LocalDate dueDate;

    public LibraryItem(String title, String id, LocalDate checkedoutDate, boolean checkedOut, int loanPeriod, LocalDate dueDate) {
        this.title = title;
        this.id = id;
        this.checkedoutDate = checkedoutDate;
        this.checkedOut = checkedOut;
        this.loanPeriod = loanPeriod;
        this.dueDate = dueDate;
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
}