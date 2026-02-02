package CollectionTemplates;

import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class HashSetExample {
    public static void main(String[] args) {
//        Set<Integer> st = new HashSet<>();
//        st.add(10);
//        st.add(20);
//        st.add(70);
//        st.add(40);
//        st.add(60);
//        st.add(50);
//        st.add(30);
//        st.add(30);
//        System.out.println(st.size());
//        for(Integer i : st){
//            System.out.println(i);
//        }
        Set<Integer> ss = new LinkedHashSet<>();
//        Set<Integer> s = Collections.synchronizedSet(new LinkedHashSet<>());
        ss.add(15);
        ss.add(23);
        ss.add(11);
        ss.add(40);
        ss.add(3);
        synchronized (ss) {
            for (Integer i : ss) {
                System.out.println(i);
            }
        }
        // Capacity of a hashset
        Set<Integer> st = new HashSet<>();
        for(int i = 1; i <= 16; i++)
            st.add(i);
        System.out.println("Set size: "+st.size());

        // for thread synchronization

        Set<String> s = Collections.synchronizedSet(new HashSet<>());

        // Safe concurrent single operations:
        s.add("A");
        s.contains("A");
        s.remove("A");

        // IMPORTANT: Iteration must be manually synchronized
        synchronized (s) {
            for (String e : s) {
                // safe iteration across multiple operations
                System.out.println(e);
            }
        }
    }
}
