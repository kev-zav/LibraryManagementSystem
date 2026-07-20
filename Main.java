import java.util.ArrayList;
import java.time.LocalDate;


public class Main {
    public static void main (String[] args) {
        ArrayList<LibraryItem> items = new ArrayList<>();
        Book b1 = new Book("The Lightning Thief", "1459");
        Book b2 = new Book("Divergent", "1275");
        Book b3 = new Book("Of Mice and Men", "1597");
        Movie m1 = new Movie("The Odysseus", "2947");
        Movie m2 = new Movie("Spiderman: Brand New Day", "2005");
        Movie m3 = new Movie("Oppenheimer", "2495");
        ComicBook c1 = new ComicBook("Batman: Volume 3", "3972");
        ComicBook c2 = new ComicBook("Spiderman: Volume 24", "3907");
        ComicBook c3 = new ComicBook("Black Panther: Volume 39", "3455");
        items.add(b1);
        items.add(b2);
        items.add(b3);
        items.add(m1);
        items.add(m2);
        items.add(m3);
        items.add(c1);
        items.add(c2);
        items.add(c3);

        b1.checkOut();
        b1.setDueDate(LocalDate.now().minusDays(5));
        m3.checkOut();
        m3.setDueDate(LocalDate.now().minusDays(10));
        c2.checkOut();
        c2.setDueDate(LocalDate.now().minusDays(12));

        for (LibraryItem i : items) {
            if (i.getDueDate() == null) {
                System.out.println(i.getId() + "|" + i.getTitle() + "|" + " Has not been checked out.");
            } else {
                double fee = i.getLateFee();
                System.out.println(i.getId() + "|" + i.getTitle() + "|" + "Late fee is: $" + fee);
            }
        }
    }
}