package CollectionTemplates;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.*;

public class ArraylistExample {
    public static void main() {
//        ArrayList<String> lis = new ArrayList<>();
//        lis.add("banana");
//        lis.add("apple");
//        lis.add("date");
//        lis.add(3, "grape");
//        List<String>l = new ArrayList<>();
//        l.add("10");
//        l.add("2");
//        l.add("1");
//        l.remove("10");
//        lis.addAll(l);
//        l.sort(Comparator.comparing(a -> a));
//        System.out.println(l);
////        lis.sort((a, b) -> a.length() - b.length());
//        lis.sort(Comparator.comparing(s -> s));
//        System.out.println(lis);

        ArrayList<String> list = new ArrayList<>();

        list.add("A");                // Collection.add (implemented/overridden by ArrayList)
        list.add(0, "B");             // List.add(index, element)
        String x = list.get(1);       // List.get(index)
        list.set(1, "C");             // List.set(index, element)
        list.remove("B");             // Collection.remove(Object) (ArrayList override)
        list.remove(0);               // List.remove(index)
        list.add("10");
        list.add("20");
        list.addFirst("Initial");
        list.addLast("Z");
        list.forEach(System.out::println); // Iterable.forEach (default)
        list.sort(String::compareTo); // List.sort (default in List, ArrayList may not override)
        ArrayList<String> copy = (ArrayList<String>) list.clone(); // Object.clone (public in ArrayList)
        System.out.println(list);
        System.out.println(copy);
    }
}
