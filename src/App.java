public class App {
    public static void main(String[] args) throws Exception {
        Library library = new Library();

        String[] options = { "1.Add a book", "2.Remove a book", "3.Search for a book", "4.Borrow a book",
                "5.Return a book", "6. Display all books", "7.Exit programm" };

        java.util.Scanner scan = new java.util.Scanner(System.in);
        int userOption = 0;
        System.out.println();
        while (userOption != 7) {
            System.out.println("Introduce una de las siguientes opciones >>> \n\n");
            for (String s : options) {
                System.out.println(s);
            }
            userOption = scan.nextInt();
            scan.nextLine();
            switch (userOption) {
                case 1:
                    System.out.println("Print the book's title: ");
                    String bookTitle = scan.nextLine();
                    System.out.println("Print the book's author: ");
                    String bookAuthor = scan.nextLine();
                    System.out.println("Print the book's ISBN: ");
                    String bookISBN = scan.nextLine();
                    Book newBook = new Book(bookTitle, bookAuthor, bookISBN);
                    library.addBook(newBook);
                    System.out.println("*************");
                    break;
                case 2:
                    System.out.println("Print the isbn of the book you want to remove");
                    String isbn = scan.nextLine();
                    library.removeBook(isbn);
                    System.out.println("*************");
                    break;
                case 3:
                    System.out.println("Print the book you want to search for");
                    String title = scan.nextLine();
                    library.findBooksByTitle(title);
                    System.out.println("*************");
                    break;
                case 4:
                    System.out.println("Print the isbn of the book that you will borrow");
                    String isbnBorrow = scan.nextLine();
                    library.borrowBook(isbnBorrow);
                    System.out.println("*************");
                    break;
                case 5:
                    System.out.println("Print the isbn of the book that you are returning");
                    String isbnReturn = scan.nextLine();
                    library.returnBook(isbnReturn);
                    System.out.println("*************");
                    break;
                case 6:
                    library.displayAllBooks();
                    if (library.amountOfBooks() != 0) {
                        System.out.println("*** ALL BOOKS HAVE BEEN DISPLAYED ***");
                    }
                    System.out.println("*************");
                    break;
                case 7:
                    System.out.println("*** CLOSING THE PROGRAMM ***");
                    break;
                default:
                    System.out.println("Print the correct option (1-7) >>>");
                    break;
            }
        }

        scan.close();

    }
}
