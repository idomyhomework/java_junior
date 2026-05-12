import java.util.ArrayList;

/**
 * La clase lanzadora del proyecto, aqui se ejecutan todos los metodos de la
 * biblioteca
 * 
 * 
 *
 * @author Alexander Shcheglov
 * @version 1.0
 */

public class App {
    public static void main(String[] args) throws Exception {
        Library library = new Library();

        String[] options = { "1.Añadir libro", "2.Quitar libro", "3.Buscar libro (titulo)", "4.Prestar libro",
                "5.Devolver libro", "6. Mostrar todos los libros", "7.Salir del programa" };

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
                    System.out.println("Introduce el título del libro");
                    String bookTitle = scan.nextLine();
                    System.out.println("Quien es el autor del libro?");
                    String bookAuthor = scan.nextLine();
                    System.out.println("Introduce el ISBN del libro: ");
                    String bookISBN = scan.nextLine();
                    Book newBook = new Book(bookTitle, bookAuthor, bookISBN);
                    library.addBook(newBook);
                    System.out.println("*************");
                    break;
                case 2:
                    System.out.println("Introduce el isbn del libro que quieres quitar: ");
                    String isbn = scan.nextLine();
                    library.removeBook(isbn);
                    System.out.println("*************");
                    break;
                case 3:
                    System.out.println("Introduce el titulo del libro que estas buscando");
                    String title = scan.nextLine();
                    ArrayList<Book> foundBooks = library.findBooksByTitle(title);
                    if (foundBooks.size() == 0) {
                        System.out.println("No hay libros con este titulo!");
                    } else {
                        System.out.println("Libros encontrados: ");
                        for (Book book : foundBooks) {
                            System.out.println(book.toString());
                        }
                    }
                    System.out.println("*************");
                    break;
                case 4:
                    System.out.println("Introduce el isbn del libro que quieres llevar");
                    String isbnBorrow = scan.nextLine();
                    library.borrowBook(isbnBorrow);
                    System.out.println("*************");
                    break;
                case 5:
                    System.out.println("Introduce el isbn del libro que estas devolviendo");
                    String isbnReturn = scan.nextLine();
                    library.returnBook(isbnReturn);
                    System.out.println("*************");
                    break;
                case 6:
                    library.displayAllBooks();
                    System.out.println("*************");
                    break;
                case 7:
                    System.out.println("*** SALIENDO ***");
                    break;
                default:
                    System.out.println("Introduce una opción correcta (1-7) >>>");
                    break;
            }
        }

        scan.close();

    }
}
