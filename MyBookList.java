public class MyBookList {
    public static void main(String[] args) {
        
        // 1.) Create the following books
        Book book1 = new Book("Rich Dad Poor Dad", "Robert Kiyosaki", 1997);
        Book book2 = new Book("The Power of Habit", "Charles Duhigg", 2012);
        Book book3 = new Book("Atomic Habits", "James Clear", 2018);
        Book book4 = new Book("Java Programming", "John Doe", 2020);
        Book book5 = new Book("Harry Potter and the Goblet of Fire", "J.K. Rowling", 2000); // my favorite

        // 2.) Display details of each book
        System.out.println("=== Output for #2 ===");
        book1.displayDetails();
        book2.displayDetails();
        book3.displayDetails();
        book4.displayDetails();
        book5.displayDetails();

        System.out.println();

        // 3.) Change page of Rich Dad Poor Dad (50) and Atomic Habits (100)
        book1.changePage(50);
        book3.changePage(100);

        System.out.println("=== Output for #3 ===");
        book1.displayDetails();
        book3.displayDetails();

        System.out.println();

        // 4.) Change current page of favorite book
        book5.changePage(300); // example page number for Harry Potter

        System.out.println("=== Output for #4 ===");
        book5.displayDetails();

        System.out.println();

        // 5.) Change author of Java Programming
        book4.setAuthor("Jane Smith");

        System.out.println("=== Output for #5 ===");
        book4.displayDetails();

        System.out.println();

        // 6.) Store books in array and display titles after 2010
        Book[] books = {book1, book2, book3, book4, book5};

        System.out.println("=== Output for #6 ===");
        System.out.println("Books published after 2010:");
        for (Book b : books) {
            if (b.getYearPublished() > 2010) {
                System.out.println("- " + b.getTitle());
            }
        }
    }
}
