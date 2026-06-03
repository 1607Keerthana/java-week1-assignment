import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

    public static void main(String[] args) {

        Queue<String> customers = new LinkedList<>();

        // Add elements
        customers.add("Arjun");
        customers.add("Keerthana");
        customers.add("Rahul");

        System.out.println("Queue: " + customers);

        // View first element
        System.out.println("\nFirst Customer: " + customers.peek());

        // Remove first element
        System.out.println("\nServed Customer: " + customers.poll());

        System.out.println("\nQueue After Service:");
        System.out.println(customers);

        // Add another customer
        customers.add("Priya");

        System.out.println("\nQueue After Adding New Customer:");
        System.out.println(customers);
    }
}