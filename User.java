package librarymanagementsystem;
import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private String userId;
    private List<Book> borrowedBooks;

    public User(String name,String userId) {
        this.name = name;
        this.userId = userId;
        borrowedBooks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }
    public String getUserId() {
        return userId;
    }
    public void borrowBook(Book book){
    if(!book.isIssued()){
        book.issue();
        borrowedBooks.add(book);
        System.out.println(name + "borrowed" + book.getTitle());
    }else{
        System.out.println("Sorry, the book" + book.getTitle() + "is already issued.");
    }
}

    public void returnBook(Book book) {
        if (borrowedBooks.contains(book)) {
            book.returnBook();
            borrowedBooks.remove(book);
            System.out.println(name + " returned " + book.getTitle());
        } else {
            System.out.println(name + " did not borrow " + book.getTitle());
        }
    }

    public void listBorrowedBooks() {
        System.out.println(name + "'s borrowed books:");
        if (borrowedBooks.isEmpty()) {
            System.out.println("No books borrowed.");
        } else {
            for (Book b : borrowedBooks) {
                System.out.println("- " + b);
            }
        }
    }
}
