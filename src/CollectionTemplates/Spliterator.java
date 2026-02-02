package CollectionTemplates;

import java.util.*;
import java.util.List;
import java.util.function.Consumer;
public class Spliterator {
    public static void main(String[] args) {
        List<String> languages = new ArrayList<>();
        languages.add("C");
        languages.add("C++");
        languages.add("Go");
        languages.add("Java");
        languages.add("Python");
        languages.add("Ruby");
        java.util.Spliterator<String> spliterator = languages.spliterator();
        System.out.println("Characteristics: " + spliterator.characteristics());
        System.out.println("Estimated size: " + spliterator.estimateSize());
        // sequential traversal
//        spliterator.forEachRemaining(System.out::println);
//        //Splitting the arraylist using trySplit()
        java.util.Spliterator<String> sp1 = languages.spliterator();
        java.util.Spliterator<String> sp2 = sp1.trySplit();
        java.util.Spliterator<String> sp3 = sp2.trySplit();
        java.util.Spliterator<String> sp4 = sp3.trySplit();
//        System.out.println("sp3:");
//        if(sp3 != null)
//            sp3.forEachRemaining(System.out::println);
//        System.out.println("Sp4:");
//        if(sp4 != null)
//            sp4.forEachRemaining(System.out::println);
//        //if(sp5 != null)
//            //sp5.forEachRemaining(System.out::println);
//        //if(sp6 != null)
//            //sp6.forEachRemaining(System.out::println);
//        System.out.println("First Half:");
//        if(sp2 != null){
//            sp2.forEachRemaining(System.out::println);
//        }
//        System.out.println("Second Half: ");
//        if(sp1 != null)
//            sp1.forEachRemaining(System.out::println);
        //can we make arraylist of spliterators..?
        System.out.println("ArrayList of spliterators: ");
        ArrayList<java.util.Spliterator<String>> lis = new ArrayList<>();
        lis.add(sp1);
        lis.add(sp2);
        lis.add(sp3);
        for(java.util.Spliterator<String> s : lis){
            System.out.println("\n Spliterator for each trySplit(): ");
            s.forEachRemaining(System.out::println);
        }
    }
}
