package librarymanagementsystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Library Management System!");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add Book");
            System.out.println("2. Add User");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. List Borrowed Books");
            System.out.println("6. Exit");
            System.out.println("7. View Available Books");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: // Add Book
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();
                    Book book = new Book(title, author);
                    library.addBook(book);
                    break;

                case 2: // Add User
                    System.out.print("Enter user name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter user ID: ");
                    String userId = scanner.nextLine();
                    User user = new User(name, userId);
                    library.addUser(user);
                    break;

                case 3: // Borrow Book
                    System.out.print("Enter user ID: ");
                    String borrowUserId = scanner.nextLine();
                    User borrowUser = library.findUserById(borrowUserId);
                    if (borrowUser != null) {
                        System.out.print("Enter book title: ");
                        String borrowTitle = scanner.nextLine();
                        Book bookToBorrow = library.findBookByTitle(borrowTitle);
                        if (bookToBorrow != null) {
                            borrowUser.borrowBook(bookToBorrow);
                        } else {
                            System.out.println("Book not found.");
                        }
                    }
                    break;

                case 4: // Return Book
                    System.out.print("Enter user ID: ");
                    String returnUserId = scanner.nextLine();
                    User returnUser = library.findUserById(returnUserId);
                    if (returnUser != null) {
                        System.out.print("Enter book title: ");
                        String returnTitle = scanner.nextLine();
                        Book bookToReturn = library.findBookByTitle(returnTitle);
                        if (bookToReturn != null) {
                            returnUser.returnBook(bookToReturn);
                        } else {
                            System.out.println("Book not found.");
                        }
                    }
                    break;

                case 5: // List Borrowed Books
                    System.out.print("Enter user ID: ");
                    String listUserId = scanner.nextLine();
                    User listUser = library.findUserById(listUserId);
                    if (listUser != null) {
                        listUser.listBorrowedBooks();
                    }
                    break;

                case 6: // Exit
                    System.out.println("Exiting the system. Goodbye!");
                    break;
                case 7:
                    library.listAvailableBooks();
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
