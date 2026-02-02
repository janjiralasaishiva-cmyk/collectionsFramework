package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringWithVowels {
    static void main() {
        List<String> lis = Arrays.asList("apple", "banana", "kiwi", "orange", "pear", "oai");
        List<String> res = lis.stream().filter(s -> s.matches("[aeiouAEIOU]+")).collect(Collectors.toList());
        for(String s: res)
            System.out.println(s);
    }
}
