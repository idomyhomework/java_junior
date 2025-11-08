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

    // getters

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getISBN() {
        return isbn;
    }

    public Boolean isBookAvailable(){
        return isAvailable;
    }

    public String bookAvailable() {
       return isAvailable ? "Available" : "Not available";
    }

    // setters

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setISBN(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public String toString() {
        return "Book title: '" + this.getTitle() + "'\n Book Author: " + this.getAuthor() + "\n Book ISBN: "
                + this.getISBN() + "\n Availability: " + this.bookAvailable() + "\n";
    }
}