package librarymanagementsystem;

public class Book {
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String title , String author){
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public String getTitle() {
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public boolean isIssued(){
        return isIssued;
    }

    public void issue(){
        if(!isIssued){
            isIssued = false;
        } else{
            System.out.println("Book was not issued.");
        }
    }
    public void returnBook() {
        if (isIssued) {
            isIssued = false;
        } else {
            System.out.println("Book was not issued.");
        }
    }

    @Override
    public String toString(){
        return title + "by" + author + (isIssued ? "[Issued]" : "");
    }
}
