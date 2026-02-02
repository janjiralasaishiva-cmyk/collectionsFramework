package streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class LongestString {
    static void main() {
        List<String> lis = List.of("Sai", "Shiva", "Krishna");
        Optional<String> res = lis.stream().max((s1, s2) -> s1.length() - s2.length());
        Optional<String> op = lis.stream().sorted((s1, s2) -> s2.length() - s1.length()).findFirst();
        Optional<String> ops = lis.stream().max(Comparator.comparingInt(String::length));
        System.out.println(ops.get());
        String result = res.get();
        System.out.println(result);
        System.out.println(op.get());
    }
}
