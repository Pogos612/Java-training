public class Book {
    private String bookTitle;
    private String author;
    private int publicationYear;
    private boolean isAvailable;

    public Book() {
        bookTitle = "Unknown";
        author = "Unknown";
        publicationYear = 0;
        isAvailable = false;
    }

    public Book(String bookTitle, String author, int publicationYear, boolean isAvailable) {
        this.bookTitle = bookTitle;
        this.author = author;
        this.publicationYear = publicationYear;
        this.isAvailable = isAvailable;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getAuthor() {
        return author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public boolean checkOut() {
        if (isAvailable == true) {
            isAvailable = false;
            return true;
        }
        return false;
    }

    public boolean returnBook() {
        if (isAvailable == false) {
            isAvailable = true;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Book Title: " + bookTitle + "\nAuthor: " + author + "\nPublication Year: " + publicationYear
                + "\nAvailable: " + isAvailable;
    }
}