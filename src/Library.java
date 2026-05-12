
/**
 * Representa una biblioteca con su colección de libros.
 * Contiene todos los metodos necesarios para el funcionamiento completo de una biblioteca
 * 
 *
 * @author Alexander Shcheglov
 * @version 1.0
 */

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> booksLibrary = new ArrayList<>();

    /**
     * Metodo para añadir un libro nuevo a la biblioteca
     * 
     * @param Book - objeto Libro, creado por su constructor propio
     * 
     */
    public void addBook(Book book) {
        for (int i = 0; i < booksLibrary.size(); i++) {
            if (booksLibrary.get(i).getISBN().equalsIgnoreCase(book.getISBN())) {
                System.out.println("El libro ya fue añadido");
                return;
            }
        }
        booksLibrary.add(book);
        System.out.println("El libro " + book.getTitle() + " fue añadido al sistema");
    }

    /**
     * Metodo para quitar un libro de la biblioteca
     * 
     * @param isbn - el código isbn, busca este código entre todos los libros de
     *             la biblioteca.
     * 
     */

    public void removeBook(String isbn) {
        for (int i = 0; i < booksLibrary.size(); i++) {
            if (booksLibrary.get(i).getISBN().equalsIgnoreCase(isbn)) {
                booksLibrary.remove(i);
                System.out.println("El libro fue borrado del sistema!");
                return;
            }
        }

        System.out.println("No hay libros con este código " + isbn);
    }

    /**
     * Metodo para quitar un libro de la biblioteca
     * 
     * @param title - el titulo del libro necesario para buscar, busca este titulo
     *              entre todos los libros de
     *              la biblioteca.
     * @return Array List de los libros encontrados.
     * 
     */

    public ArrayList<Book> findBooksByTitle(String title) {
        ArrayList<Book> foundBooks = new ArrayList<>();
        for (Book book : booksLibrary) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                foundBooks.add(book);
            }
        }

        return foundBooks;

    }

    /**
     * Metodo para mostrar todos los libros de la biblioteca.
     * 
     * 
     */

    public void displayAllBooks() {
        if (booksLibrary.isEmpty()) {
            System.out.println("No hay libros en la librería");
            return;
        }

        for (Book book : booksLibrary) {
            System.out.println(book);
            System.out.println("-----");
        }

    }

    /**
     * Metodo para quitar un libro de la biblioteca
     * 
     * @param isbn - el código isbn, busca este código entre todos los libros de
     *             la biblioteca. Si el libro con este código existe, el libro se
     *             vuelve como "prestado" y no pierde su disponibilidad en la
     *             biblioteca
     * 
     */

    public void borrowBook(String isbn) {
        for (int i = 0; i < booksLibrary.size(); i++) {
            if (booksLibrary.get(i).getISBN().equalsIgnoreCase(isbn)) {
                if (booksLibrary.get(i).isBookAvailable()) {
                    booksLibrary.get(i).setAvailable(false);
                    System.out.println("El libro fue prestado.");
                } else {
                    System.out.println("El libro ya está prestado por la librería.");
                }
                return;
            }

        }
    }

    /**
     * Metodo para devolver un libro a la biblioteca
     * 
     * @param isbn - el código isbn, busca este código entre todos los libros de
     *             la biblioteca. Si el libro con este código existe, el libro se
     *             vuelve como "devuelto" y vuelve a tener su disponibilidad en la
     *             biblioteca
     * 
     */

    public void returnBook(String isbn) {
        for (int i = 0; i < booksLibrary.size(); i++) {
            if (booksLibrary.get(i).getISBN().equalsIgnoreCase(isbn)) {
                if (!booksLibrary.get(i).isBookAvailable()) {
                    booksLibrary.get(i).setAvailable(true);
                    System.out.println("El libro fue devuleto.");
                } else {
                    System.out.println("El libro ya fue devuleto a la librería.");
                }

                return;

            }

        }
    }

}