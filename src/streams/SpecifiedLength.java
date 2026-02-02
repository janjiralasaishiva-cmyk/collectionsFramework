package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class SpecifiedLength {
    static void main() {
        List<String> lis = Arrays.asList("Sai", "shiva", "janjirala");
        List<String> res = lis.stream()
                .filter(s -> s.length() > 3).collect(Collectors.toList());
        System.out.println(res);
    }
}
