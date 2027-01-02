import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> libraryBooks = new ArrayList<>();
        while (true) {
            System.out.print(
                    "Choose the option you want: \n(1-Add a book, 2-View all books, 3-Search for a book by title, 4-Check out a book, \n5-Return a book, 6-Sort books, 7-View available books only, 8-Exit): ");
            String userInput;
            try {
                userInput = sc.nextLine().trim();
                if (userInput.equals("1")) {
                    System.out.println("---Add a book---");
                    System.out.print("Enter the book title: ");
                    String bookTitle = sc.nextLine().trim();
                    System.out.print("Enter the author of the book: ");
                    String author = sc.nextLine().trim();
                    System.out.print("Enter the publication year: ");
                    int publicationYear;
                    try {
                        publicationYear = Integer.parseInt(sc.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("The number of the year is invalid!");
                        continue;
                    }
                    boolean isAvailable = false;
                    int isAvailableInput;
                    System.out
                            .print("Enter the available status of the book (1-true/available, 2-false/unavailable): ");
                    try {
                        isAvailableInput = Integer.parseInt(sc.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("The number of available status is invalid!");
                        continue;
                    }
                    while (isAvailableInput != 1 && isAvailableInput != 2) {
                        System.out
                                .print("Enter again the available status of the book (1-true/available, 2-false/unavailable): ");
                        try {
                            isAvailableInput = Integer.parseInt(sc.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("The number of available status is invalid!");
                            continue;
                        }
                    }
                    if (isAvailableInput == 1) {
                        isAvailable = true;
                    } else if (isAvailableInput == 2) {
                        isAvailable = false;
                    }
                    Book b1 = new Book(bookTitle, author, publicationYear, isAvailable);
                    libraryBooks.add(b1);

                } else if (userInput.equals("2")) {
                    System.out.println("---View all books---");
                    if (libraryBooks.isEmpty()) {
                        System.out.println("The library is empty!");
                    } else {
                        for (Book book : libraryBooks) {
                            System.out.println(book);
                            System.out.println("----------------");
                        }
                    }

                } else if (userInput.equals("3")) {
                    System.out.println("---Search for a book by title---");
                    if (libraryBooks.isEmpty()) {
                        System.out.println("The library is empty!");
                        continue;
                    } else {
                        String titleInput;
                        boolean found = false;
                        System.out.print("Enter the title of the book you want to search: ");
                        try {
                            titleInput = sc.nextLine().trim();
                        } catch (NumberFormatException e) {
                            System.out.println("The title of the book is invalid!");
                            continue;
                        }
                        for (int i = 0; i < libraryBooks.size(); i++) {
                            Book b1 = libraryBooks.get(i);
                            if (b1.getBookTitle().equalsIgnoreCase(titleInput)) {
                                System.out.println(b1);
                                System.out.println("----------------------");
                                found = true;
                            }
                        }
                        if (found) {
                            System.out.println("The book has been found!");
                        } else {
                            System.out.println("The book has not been found!");
                        }
                    }
                } else if (userInput.equals("4")) {
                    System.out.println("---Check out a book---");
                    if (libraryBooks.isEmpty()) {
                        System.out.println("The library is empty!");
                        continue;
                    } else {
                        System.out.print("Enter the index of the book you want to check out: ");
                        int bookIndex = Integer.parseInt(sc.nextLine().trim());
                        while (!(bookIndex >= 0 && bookIndex < libraryBooks.size())) {
                            System.out.print("The index of the book is invalid, please enter again: ");
                            bookIndex = Integer.parseInt(sc.nextLine().trim());
                        }
                        Book b1 = libraryBooks.get(bookIndex);
                        if (b1.checkOut()) {
                            System.out.println("The book has been checked out!");
                        } else {
                            System.out.println("The book is unavailable currently!");
                        }
                    }
                } else if (userInput.equals("5")) {
                    System.out.println("---Return a book---");
                    if (libraryBooks.isEmpty()) {
                        System.out.println("The library is empty!");
                        continue;
                    } else {
                        System.out.print("Enter the index of the book you want to return: ");
                        int bookIndex = Integer.parseInt(sc.nextLine().trim());
                        while (!(bookIndex >= 0 && bookIndex < libraryBooks.size())) {
                            System.out.print("The index of the book is invalid, please enter again: ");
                            bookIndex = Integer.parseInt(sc.nextLine().trim());
                        }
                        Book b1 = libraryBooks.get(bookIndex);
                        if (b1.returnBook()) {
                            System.out.println("The book has been returned!");
                        } else {
                            System.out.println("The book is available, no need return!");
                        }
                    }
                } else if (userInput.equals("6")) {
                    System.out.println("---Sort books--");
                    if (libraryBooks.isEmpty()) {
                        System.out.println("The library is empty!");
                        continue;
                    } else {
                        System.out.print("Enter the sort option: Sorted by (1-title, 2-author, 3-publication year): ");
                        int sortInput;
                        try {
                            sortInput = Integer.parseInt(sc.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("The sort input number is invalid!");
                            continue;
                        }
                        while (sortInput != 1 && sortInput != 2 && sortInput != 3) {
                            System.out.print(
                                    "Enter the sort option again: Sorted by (1-title, 2-author, 3-publication year): ");
                            try {
                                sortInput = Integer.parseInt(sc.nextLine().trim());
                            } catch (NumberFormatException e) {
                                System.out.println("The sort input number is invalid!");
                                continue;
                            }
                        }
                        switch (sortInput) {
                            case 1:
                                System.out.println("Sorted successfully!");
                                Collections.sort(libraryBooks, new Comparator<Book>() {
                                    @Override
                                    public int compare(Book b1, Book b2) {
                                        return b1.getBookTitle().compareToIgnoreCase(b2.getBookTitle());
                                    }
                                });
                                break;
                            case 2:
                                System.out.println("Sorted successfully!");
                                Collections.sort(libraryBooks, new Comparator<Book>() {
                                    @Override
                                    public int compare(Book b1, Book b2) {
                                        return b1.getAuthor().compareToIgnoreCase(b2.getAuthor());
                                    }
                                });
                                break;
                            case 3:
                                System.out.println("Sorted successfully!");
                                Collections.sort(libraryBooks, new Comparator<Book>() {
                                    @Override
                                    public int compare(Book b1, Book b2) {
                                        return Integer.compare(b1.getPublicationYear(), b2.getPublicationYear());
                                    }
                                });
                                break;
                            default:
                                System.out.println("Sorted failed!");
                                break;
                        }

                    }
                } else if (userInput.equals("7")) {
                    System.out.println("---View available books only---");
                    if (libraryBooks.isEmpty()) {
                        System.out.println("The library is empty!");
                        continue;
                    } else {
                        boolean found = false;
                        for (Book b1 : libraryBooks) {
                            if (b1.getIsAvailable()) {
                                System.out.println(b1);
                                System.out.println("----------------------");
                                found = true;
                            }
                        }
                        if (!found) {
                            System.out.println("There are no available books!");
                        }
                    }
                } else if (userInput.equals("8")) {
                    System.out.println("Exit the program successfully!");
                    break;
                } else {
                    System.out.println("The user input is unclear, please try again");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("The number option you choose is invalid!");
                continue;
            }
        }
        sc.close();
    }

}
