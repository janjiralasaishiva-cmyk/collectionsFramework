package streams;

import java.util.List;
import java.util.stream.Collectors;

public class SortStringsInAscending {
    static void main() {
        List<String> lis = List.of("sai", "shiva", "janjirala");
        List<String> res = lis.stream().sorted((s2, s1) -> s2.length() - s1.length()).collect(Collectors.toList());
        System.out.println(res);
    }
}
