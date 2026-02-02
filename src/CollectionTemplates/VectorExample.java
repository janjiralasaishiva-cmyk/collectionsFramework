package CollectionTemplates;

import java.util.Vector;

public class VectorExample {
    public static void main(String args[]) {
        Vector<Integer> vector = new Vector<>();
        System.out.println("Initial capacity: " + vector.capacity());

        // Add elements
        vector.add(10);
        vector.add(20);
        vector.add(30);
        vector.add(40);
        vector.add(50);
        System.out.println("Capacity after adding 5 elements: " + vector.capacity()); // still 5

        // Add one more element (triggers capacity increase)
        vector.add(60);
        vector.add(20);
        vector.add(30);
        vector.add(40);
        vector.add(50);
        vector.add(20);
        System.out.println("Capacity after adding 6th element: " + vector.capacity()); // usually doubles to 10
    }
}
