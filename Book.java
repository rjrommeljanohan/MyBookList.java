public class Book {
    private String title;
    private String author;
    private int yearPublished;
    private int currentPage;

    // Constructor
    public Book(String title, String author, int yearPublished) {
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
        this.currentPage = 0;
    }

    // Display details
    public void displayDetails() {
        System.out.println("Title: " + title +
                           ", Author: " + author +
                           ", Year: " + yearPublished +
                           ", Current Page: " + currentPage);
    }

    // Change page
    public void changePage(int newPage) {
        if (newPage >= 0) {
            this.currentPage = newPage;
        }
    }

    // Setter for author
    public void setAuthor(String author) {
        this.author = author;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public int getYearPublished() {
        return yearPublished;
    }
}
