import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Map;

public class LibraryManagementSystem {
    static final int CURRENT_YEAR = java.time.Year.now().getValue();

    static class Book {
        private String title;
        private String author;
        private String genre;
        private int publicationYear;

        public Book() {
            title = "Unknown";
            author = "Unknown";
            genre = "Unknown";
            publicationYear = 0;
        }

        public Book(String title, String author, String genre, int publicationYear) {
            this.title = title;
            this.author = author;
            this.genre = genre;
            this.publicationYear = publicationYear;
        }

        public String getTitle() {
            return this.title;
        }

        public String getAuthor() {
            return this.author;
        }

        public String getGenre() {
            return this.genre;
        }

        public int getPublicationYear() {
            return this.publicationYear;
        }

        @Override
        public String toString() {
            return "\nBook title: " + title + "\nAuthor: " + author + "\nGenre: " + genre + "\nPublication year: "
                    + publicationYear;
        }
    }

    private static boolean isValidText(String text) {
        if (text == null || text.trim().isEmpty()) {
            return false;
        }
        return true;
    }

    private static boolean isValidYear(int year) {
        if (year >= 1000 && year <= CURRENT_YEAR) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Book> libraryBooks = new HashMap<>();
        String userInput;
        System.out.println("---WELCOME TO THE LIBRARY BOOK MANAGEMENT SYSTEM---");
        while (true) {
            System.out.print(
                    "Enter the option you want \n(1-Add a book, 2-View all books, 3-Search for a book, 4-Remove a book, 5-View sorted books (by ISBN), 6-Exit): ");
            try {
                userInput = sc.nextLine().trim();
                if (userInput.equals("1")) {
                    System.out.println("---Add a book---");
                    String isbn;
                    System.out.print("Enter the International Standard Book Number (ISBN): ");

                    isbn = sc.nextLine().trim();

                    while (!isValidText(isbn)) {
                        System.out.print("The ISBN is invalid, please enter again: ");

                        isbn = sc.nextLine().trim();

                    }
                    if (libraryBooks.containsKey(isbn)) {
                        System.out.println("The ISBN is already in the table, please add different ISBN!");
                        continue;
                    }
                    String title;
                    System.out.print("Enter the book title: ");

                    title = sc.nextLine().trim();

                    while (!isValidText(title)) {
                        System.out.print("The title is invalid, please enter again: ");

                        title = sc.nextLine().trim();

                    }
                    String author;
                    System.out.print("Enter the author: ");

                    author = sc.nextLine().trim();

                    while (!isValidText(author)) {
                        System.out.print("The author is invalid, please enter again: ");

                        author = sc.nextLine().trim();

                    }
                    String genre;
                    System.out.print("Enter the genre of the book: ");

                    genre = sc.nextLine().trim();

                    while (!isValidText(genre)) {
                        System.out.print("The genre is invalid, please enter again: ");

                        genre = sc.nextLine().trim();

                    }
                    int publicationYear;
                    System.out.print("Enter the publication year of the book: ");
                    publicationYear = Integer.parseInt(sc.nextLine().trim());
                    while (!isValidYear(publicationYear)) {
                        System.out.print(
                                "The publication year is invalid, enter the publication year of the book again: ");
                        publicationYear = Integer.parseInt(sc.nextLine().trim());
                    }
                    Book book = new Book(title, author, genre, publicationYear);
                    libraryBooks.put(isbn, book);
                } else if (userInput.equals("2")) {
                    if (libraryBooks.isEmpty()) {
                        System.out.println("The library system has no books!");
                        continue;
                    } else {
                        for (String bookID : libraryBooks.keySet()) {
                            System.out.println(
                                    "International Standard Book Number: " + bookID + libraryBooks.get(bookID));
                            System.out.println("-----------------------");

                        }
                    }
                } else if (userInput.equals("3")) {
                    System.out.println("---Search for a book---");
                    if (libraryBooks.isEmpty()) {
                        System.out.println("The library system has no books for searching!");
                        continue;
                    } else {
                        String isbnInput;
                        System.out.print("Enter the International Standard Book Number(ISBN) for searching: ");
                        isbnInput = sc.nextLine().trim();
                        while (!isValidText(isbnInput)) {
                            System.out.print("The ISBN is invalid, please enter again to search: ");
                            isbnInput = sc.nextLine().trim();
                        }
                        boolean found = false;
                        for (String bookID : libraryBooks.keySet()) {
                            if (bookID.equals(isbnInput)) {
                                System.out.println(
                                        "International Standard Book Number: " + bookID + libraryBooks.get(bookID));
                                found = true;
                                System.out.println("-----------------------");
                            }
                        }
                        if (!found) {
                            System.out.println("There is no books with the ISBN that user enter!");
                        }
                    }

                } else if (userInput.equals("4")) {
                    System.out.println("---Remove a book---");
                    if (libraryBooks.isEmpty()) {
                        System.out.println("The library system has no books for removing!");
                        continue;
                    } else {
                        System.out.print("Enter the International Standard Book Number(ISBN) for removing: ");
                        String isbnInput = sc.nextLine().trim();
                        if (libraryBooks.containsKey(isbnInput)) {
                            libraryBooks.remove(isbnInput);
                            System.out.println("The book has been removed");
                        } else {
                            System.out.println("There is no ISBN in the library");
                        }
                    }

                } else if (userInput.equals("5")) {
                    System.out.println("---View sorted books by ISBN---");
                    if (libraryBooks.isEmpty()) {
                        System.out.println("The library system has no books for sorting!");
                        continue;
                    } else {
                        TreeMap<String, Book> sortedLibrary = new TreeMap<>(libraryBooks);
                        for (Map.Entry<String, Book> entry : sortedLibrary.entrySet()) {
                            System.out.println(
                                    "International Standard Book Number: " + entry.getKey() + entry.getValue());
                            System.out.println("-----------------------");
                        }
                    }
                } else if (userInput.equals("6")) {
                    System.out.println("Exit the program!");
                    break;
                } else {
                    System.out.println("The user input is invalid!");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("The user input number is invalid!");
                continue;
            }

        }
        sc.close();
    }
}