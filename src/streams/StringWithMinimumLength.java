package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StringWithMinimumLength {
    static void main() {
        List<String> lis = Arrays.asList("apple", "banana", "kiwi", "orange", "pear");
        Optional<String> res = lis.stream().min(Comparator.comparingInt(String::length));
        System.out.println(res.get());

    }
}
