/**
 * Representa un libro dentro de una biblioteca.
 * Contiene información sobre su título, autor, código ISBN y estado de
 * préstamo.
 *
 * @author Alexander Shcheglov
 * @version 1.0
 */

public class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
    }

    /**
     *
     * @return devuelve el título del libro
     */

    public String getTitle() {
        return title;
    }

    /**
     *
     * @return devuelve al autor del libro
     */

    public String getAuthor() {
        return author;
    }

    /**
     *
     * @return devuelve el ISBN del libro
     */

    public String getISBN() {
        return isbn;
    }

    /**
     *
     * @return devuelve true si el libro esta disponible, false si esta prestado
     */

    public Boolean isBookAvailable() {
        return isAvailable;
    }

    /**
     *
     * @return devuelve un string que se utiliza en la funcioón toString() para
     *         mostrar la información del objeto.
     */

    private String bookAvailable() {
        return isAvailable ? "Disponible" : "No disponible";
    }

    /**
     * Manejo de disponibilidad de cierto libro
     * 
     * @param available - true o false
     * 
     */
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    /**
     *
     * @return devuelve un string con toda la información del objeto
     * 
     */
    @Override
    public String toString() {
        return "Book title: '" + this.getTitle() + "'\n Book Author: " + this.getAuthor() + "\n Book ISBN: "
                + this.getISBN() + "\n Availability: " + this.bookAvailable() + "\n";
    }
}