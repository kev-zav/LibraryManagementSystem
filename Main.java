import java.util.ArrayList;
import java.util.Scanner;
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

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("What would you like to do? ");
            System.out.println("1. View book catalog");
            System.out.println("2. View movie catalog");
            System.out.println("3. View comic catalog");
            System.out.println("4. Add item to library collection");
            System.out.println("5. Check fee for overdue item");
            System.out.println("6. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clears the leftover newline character

            switch (choice) {
                case 1:
                    for (LibraryItem b : items) {
                        if (b instanceof Book) {
                            if (b.getCheckedOut()) {
                                System.out.println(b.getId() + "|" + b.getTitle() + "|" + b.getDueDate());
                            } else {
                                System.out.println(b.getId() + "|" + b.getTitle() + "|" + "Available for checkout");
                            }
                        }
                    }
                    while (true) {
                        System.out.println("Would you like to check out a book?");
                        String response = scanner.nextLine();

                        if ("yes".equalsIgnoreCase(response)) {
                            System.out.println("What book would you like to check out?");
                            boolean found = false;
                            String selectedBook = scanner.nextLine();

                            for (LibraryItem b : items) {
                                if (b.getTitle().equalsIgnoreCase(selectedBook)) {
                                   b.checkOut();
                                   System.out.println("You have checked out " + b.getTitle() + ".");
                                   System.out.println("Return back by " + b.getDueDate());
                                   found = true;
                                   break;
                                }
                            }
                            if (!found) {
                                System.out.println("Enter an available book");
                                continue;
                            }
                            break;
                        } else {
                            break;
                        }
                    }
                    break;
                case 2:
                    for (LibraryItem m : items) {
                        if (m instanceof Movie) {
                            if (m.getCheckedOut()) {
                                System.out.println(m.getId() + "|" + m.getTitle() + "|" + m.getDueDate());
                            } else {
                                System.out.println(m.getId() + "|" + m.getTitle() + "|" + "Available for checkout");
                            }
                        }
                    }
                    while (true) {
                        System.out.println("Would you like to check out a movie?");
                        String response = scanner.nextLine();

                        if ("yes".equalsIgnoreCase(response)) {
                            System.out.println("What movie would you like to check out?");
                            boolean found = false;
                            String selectedMovie = scanner.nextLine();

                            for (LibraryItem m : items) {
                                if (m.getTitle().equalsIgnoreCase(selectedMovie)) {
                                   m.checkOut();
                                   System.out.println("You have checked out " + m.getTitle() + ".");
                                   System.out.println("Return back by " + m.getDueDate());
                                   found = true;
                                   break;
                                }
                            }
                            if (!found) {
                                System.out.println("Enter an available movie");
                                continue;
                            }
                            break;
                        } else {
                            break;
                        }
                    }
                    break;

                case 3:
                    for (LibraryItem c : items) {
                        if (c instanceof ComicBook) {
                            if (c.getCheckedOut()) {
                                System.out.println(c.getId() + "|" + c.getTitle() + "|" + c.getDueDate());
                            } else {
                                System.out.println(c.getId() + "|" + c.getTitle() + "|" + "Available for checkout");
                            }
                        }
                    }
                    while (true) {
                        System.out.println("Would you like to check out a comic book?");
                        String response = scanner.nextLine();

                        if ("yes".equalsIgnoreCase(response)) {
                            System.out.println("What comic book would you like to check out?");
                            boolean found = false;
                            String selectedComicBook = scanner.nextLine();

                            for (LibraryItem c : items) {
                                if (c.getTitle().equalsIgnoreCase(selectedComicBook)) {
                                   c.checkOut();
                                   System.out.println("You have checked out " + c.getTitle() + ".");
                                   System.out.println("Return back by " + c.getDueDate());
                                   found = true;
                                   break;
                                }
                            }
                            if (!found) {
                                System.out.println("Enter an available comic book");
                                continue;
                            }
                            break;
                        } else {
                            break;
                        }
                    }
                    break;

                case 4:
                    System.out.println("What type of media is being added?");
                    System.out.println("1. Book");
                    System.out.println("2. Movie");
                    System.out.println("3. Comic Book");
                    int mediaType = scanner.nextInt();
                    scanner.nextLine(); // Clears the leftover newline character
                    
                    switch (mediaType) {
                        case 1: {
                            System.out.println("Book title: ");
                            String title = scanner.nextLine();
                            System.out.println("Assign a Book ID: ");
                            String id = scanner.nextLine();
                            Book newBook = new Book(title, id);
                            items.add(newBook);
                        }
                        break;

                        case 2: {
                            System.out.println("Movie title: ");
                            String title = scanner.nextLine();
                            System.out.println("Assign a Movie ID: ");
                            String id = scanner.nextLine();
                            Movie newMovie = new Movie(title, id);
                            items.add(newMovie);
                        }
                        break;

                        case 3: {
                            System.out.println("Comic book title: ");
                            String title = scanner.nextLine();
                            System.out.println("Assign a Comic Book ID: ");
                            String id = scanner.nextLine();
                            ComicBook newComicBook = new ComicBook(title, id);
                            items.add(newComicBook);
                        }
                        break;
                    }
                    break;


                case 5: {
                    System.out.println("What item are you checking?");
                    String itemCheck = scanner.nextLine();
                    for (LibraryItem i : items) {
                        if (itemCheck.equalsIgnoreCase(i.getTitle())) {
                            System.out.println("Enter the days overdue: ");
                            int daysOverdue = scanner.nextInt();
                            i.setDueDate(LocalDate.now().minusDays(daysOverdue));
                            i.getLateFee();
                            System.out.println("The late fee would be $" + i.getLateFee());
                        }
                    }





                }
                break;

                case 6:
                    running = false;
                    break;
            }
        }
        scanner.close();
    }
}