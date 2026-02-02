package CollectionTemplates;

import java.util.*;

public class LinkedListExample {
    public static void main(String args[]) {
        LinkedList<String> ll = new LinkedList<>();
        ll.add("Brushing");
        ll.add("Bathing");
        ll.add("Office");
        ll.add("Work");
        for (String i : ll) {
            System.out.println(i);
        }
        Deque<String> dq = new LinkedList<>();
        dq.add("Hi");
        dq.add("Hello");
    }
}
