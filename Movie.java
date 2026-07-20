import java.time.LocalDate;
import java.time.temporal.*;

public class Movie extends LibraryItem {

    public Movie (String title, String id) {
        super(title, id, 7);
    }
    @Override 
    public double getLateFee(){
        long daysLate = ChronoUnit.DAYS.between(getDueDate(), LocalDate.now());
        double lateFee = daysLate * 5;
        return lateFee;
    }
}