package librarymanagementsystem;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added book: " + book);
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("Added user: " + user.getName());
    }



    public User findUserById(String userId) {
        for (User u : users) {
            if (u.getUserId().equals(userId)) {
                return u;
            }
        }
        System.out.println("User with ID " + userId + " not found.");
        return null;
    }
    public Book findBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        System.out.println("Book with title \"" + title + "\" not found.");
        return null;
    }

    public void listAvailableBooks() {
        System.out.println("Available books:");
        boolean found = false;
        for (Book book : books) {
            if (!book.isIssued()) {
                System.out.println("-  " + book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available books at the moment.");
        }
    }


}

