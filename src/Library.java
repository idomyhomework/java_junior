import java.util.ArrayList;

public class Library {

    private ArrayList<Book> booksLibrary = new ArrayList<>();

    public void addBook(Book book) {
        for (int i = 0; i < booksLibrary.size(); i++) {
            if (booksLibrary.get(i).getISBN().equalsIgnoreCase(book.getISBN())) {
                System.out.println("The book already exists in the system");
                return;
            }
        }
        booksLibrary.add(book);
        System.out.println("The book " + book.getTitle() + " was added successfully");
    }

    public void removeBook(String isbn) {
        for (int i = 0; i < booksLibrary.size(); i++) {
            if (booksLibrary.get(i).getISBN().equalsIgnoreCase(isbn)) {
                booksLibrary.remove(i);
                return;
            }
        }

        System.out.println("Book with ISBN " + isbn + " not found");
    }

    public ArrayList<Book> findBooksByTitle(String title) {
        ArrayList<Book> foundBooks = new ArrayList<>();
        for (Book book : booksLibrary) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                foundBooks.add(book);
            }
        }

        return foundBooks;

    }

    public void displayAllBooks() {
        if (booksLibrary.isEmpty()) {
            System.out.println("No books in the library");
            return;
        }

        for (Book book : booksLibrary) {
            System.out.println(book);
            System.out.println("-----");
        }

    }

    public void borrowBook(String isbn) {
        for (int i = 0; i < booksLibrary.size(); i++) {
            if (booksLibrary.get(i).getISBN().equalsIgnoreCase(isbn)) {
                if (booksLibrary.get(i).isBookAvailable()) {
                    booksLibrary.get(i).setAvailable(false);
                    System.out.println("The book was borrowed successfully");
                } else {
                    System.out.println("The book is already borrowed");
                }
                return;
            }

        }
    }

    public void returnBook(String isbn) {
        for (int i = 0; i < booksLibrary.size(); i++) {
            if (booksLibrary.get(i).getISBN().equalsIgnoreCase(isbn)) {
                if (!booksLibrary.get(i).isBookAvailable()) {
                    booksLibrary.get(i).setAvailable(true);
                    System.out.println("The book was returned successfully");
                } else {
                    System.out.println("The book was not borrowed");
                }

                return;

            }

        }
    }

    public Integer amountOfBooks(){
        return booksLibrary.size();
    }

}