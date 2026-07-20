import java.time.LocalDate;
import java.time.temporal.*;

public class ComicBook extends LibraryItem {

    public ComicBook (String title, String id) {
        super(title, id, 10);
    }
    @Override
    public double getLateFee() {
        long daysLate = ChronoUnit.DAYS.between(getDueDate(), LocalDate.now());
        double lateFee = daysLate * 4.50;
        return lateFee;
    }
}