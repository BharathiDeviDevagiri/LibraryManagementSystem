import java.util.ArrayList;
import java.util.Scanner;


// Book Class
class Book {

    int bookID;
    String title;
    String author;

    // Constructor
    Book(int bookID, String title, String author) {

        this.bookID = bookID;
        this.title = title;
        this.author = author;
    }
}


public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Book> books = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("===================================");

            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("\nEnter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    books.add(new Book(id, title, author));

                    System.out.println("\nBook Added Successfully!");

                    break;


                case 2:

                    if (books.isEmpty()) {

                        System.out.println("\nNo Books Available.");

                    } else {

                        System.out.println("\nAVAILABLE BOOKS");

                        for (Book b : books) {

                            System.out.println("-------------------------");
                            System.out.println("Book ID : " + b.bookID);
                            System.out.println("Title   : " + b.title);
                            System.out.println("Author  : " + b.author);
                        }

                    }

                    break;


                case 3:

                    System.out.print("\nEnter Book Title: ");
                    String searchTitle = sc.nextLine();

                    boolean found = false;

                    for (Book b : books) {

                        if (b.title.equalsIgnoreCase(searchTitle)) {

                            System.out.println("\nBook Found!");
                            System.out.println("Book ID : " + b.bookID);
                            System.out.println("Author  : " + b.author);

                            found = true;
                            break;
                        }
                    }

                    if (!found) {

                        System.out.println("\nBook Not Found.");
                    }

                    break;


                case 4:

                    System.out.print("\nEnter Book ID to Remove: ");
                    int removeID = sc.nextInt();

                    boolean removed = false;

                    for (int i = 0; i < books.size(); i++) {

                        if (books.get(i).bookID == removeID) {

                            books.remove(i);

                            removed = true;
                            break;
                        }
                    }

                    if (removed) {

                        System.out.println("\nBook Removed Successfully!");

                    } else {

                        System.out.println("\nBook Not Found.");
                    }

                    break;


                case 5:

                    System.out.println("\nThank You for Using Library Management System.");
                    break;


                default:

                    System.out.println("\nInvalid Choice! Please Try Again.");
            }

        } while (choice != 5);

        sc.close();
    }
}