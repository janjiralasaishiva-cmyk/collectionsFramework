package streams;

import java.util.List;
import java.util.stream.Collectors;

public class SpecificPrefix {
    static void main() {
        List<String> lis = List.of("Sai", "Shiva", "Krishna");
        List<String> ans = lis.stream().filter(s -> s.startsWith("S")).collect(Collectors.toList());
        System.out.println(ans);
    }
}
