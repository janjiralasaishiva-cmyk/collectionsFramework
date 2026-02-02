package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Top3FrequentChars {
    static void main() {
        String str = "find the top three frequently occuring characters";
        Map<Character, Long> freq = str.chars()
                .mapToObj(c -> (char)c).
                filter(c -> c != ' ').
                collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        List<Map.Entry<Character, Long>> res = freq.entrySet().stream().sorted(Comparator.comparing(Map.Entry<Character, Long>::getValue).reversed().thenComparing(Map.Entry<Character, Long>::getKey)).limit(3).collect(Collectors.toList());

//        for (Map.Entry<Character, Long> e : res) {
//            Character c = e.getKey();
//            Long count = e.getValue();
//            System.out.println(c + " -> " + count);
//        }
        System.out.println(res);
    }
}
