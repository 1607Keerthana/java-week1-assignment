import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String[] args) {

        ArrayList<String> books = new ArrayList<>();

        // Add
        books.add("Java Basics");
        books.add("OOP Concepts");
        books.add("Data Structures");

        System.out.println("Books after adding:");
        System.out.println(books);

        // Update
        books.set(1, "Advanced Java");

        System.out.println("\nBooks after update:");
        System.out.println(books);

        // Search
        if (books.contains("Java Basics")) {
            System.out.println("\nJava Basics found");
        }

        // Remove
        books.remove("Data Structures");

        System.out.println("\nBooks after removal:");
        System.out.println(books);

        // Display using loop
        System.out.println("\nDisplaying Books:");

        for (String book : books) {
            System.out.println(book);
        }
    }
}