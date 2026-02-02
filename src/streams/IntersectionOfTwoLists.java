package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class IntersectionOfTwoLists {
    static void main() {
        List<String> l1 = Arrays.asList("apple", "banana", "kiwi", "orange", "pear");
        List<String> l2 = Arrays.asList("banana", "orange", "grape", "watermelon");
        List<String> intersection = l1.stream().filter(l2::contains).collect(Collectors.toList());
        for(String s : intersection)
            System.out.println(s);
    }
}
