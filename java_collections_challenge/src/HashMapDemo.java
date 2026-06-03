import java.util.HashMap;

public class HashMapDemo {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        // Insert
        students.put(101, "Arjun");
        students.put(102, "Keerthana");
        students.put(103, "Rahul");

        System.out.println("Students:");
        System.out.println(students);

        // Retrieve
        System.out.println("\nStudent with ID 101: " + students.get(101));

        // Update
        students.put(102, "Priya");

        System.out.println("\nAfter Update:");
        System.out.println(students);

        // Check Key
        if (students.containsKey(103)) {
            System.out.println("\nID 103 exists");
        }

        // Display
        System.out.println("\nAll Students:");

        for (Integer id : students.keySet()) {
            System.out.println(id + " : " + students.get(id));
        }
    }
}