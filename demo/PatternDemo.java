import java.util.ArrayList;
import java.util.List;

public class PatternDemo {
    static class LibraryDatabase {
        private static LibraryDatabase instance;

        private LibraryDatabase() {}

        static LibraryDatabase getInstance() {
            if (instance == null) {
                instance = new LibraryDatabase();
            }
            return instance;
        }
    }

    interface Item {
        String type();
    }

    static class ItemFactory {
        static Item create(String kind) {
            if (kind.equals("book")) {
                return () -> "Book";
            }
            return () -> "DVD";
        }
    }

    interface LoanObserver {
        void onOverdue(String title);
    }

    static class Loan {
        private final List<LoanObserver> observers = new ArrayList<>();

        void addObserver(LoanObserver observer) {
            observers.add(observer);
        }

        void markOverdue(String title) {
            for (LoanObserver observer : observers) {
                observer.onOverdue(title);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Singleton same instance: "
            + (LibraryDatabase.getInstance() == LibraryDatabase.getInstance()));
        System.out.println("Factory created: " + ItemFactory.create("book").type());
        Loan loan = new Loan();
        loan.addObserver(title -> System.out.println("Overdue notice: " + title));
        loan.markOverdue("Clean Code");
    }
}
