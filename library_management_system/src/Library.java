import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully!");
    }

    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available");
            return;
        }

        for (Book b : books) {
            System.out.println("ID: " + b.bookId);
            System.out.println("Title: " + b.title);
            System.out.println("Author: " + b.author);
            System.out.println("Available: " + b.isAvailable);
            System.out.println("-------------------");
        }
    }

    public void searchBook(int id) {

        for (Book b : books) {
            if (b.bookId == id) {
                System.out.println("Book Found");
                System.out.println("ID: " + b.bookId);
                System.out.println("Title: " + b.title);
                System.out.println("Author: " + b.author);
                return;
            }
        }

        System.out.println("Book Not Found");
    }

    public void issueBook(int id) {

        for (Book b : books) {

            if (b.bookId == id) {

                if (b.isAvailable) {
                    b.isAvailable = false;
                    System.out.println("Book Issued Successfully!");
                } else {
                    System.out.println("Book Already Issued!");
                }

                return;
            }
        }

        System.out.println("Book Not Found");
    }

    public void returnBook(int id) {

        for (Book b : books) {

            if (b.bookId == id) {

                if (!b.isAvailable) {
                    b.isAvailable = true;
                    System.out.println("Book Returned Successfully!");
                } else {
                    System.out.println("Book Already Available!");
                }

                return;
            }
        }

        System.out.println("Book Not Found");
    }

    public void removeBook(int id) {

        for (int i = 0; i < books.size(); i++) {

            if (books.get(i).bookId == id) {
                books.remove(i);
                System.out.println("Book Removed Successfully!");
                return;
            }
        }

        System.out.println("Book Not Found");
    }
}