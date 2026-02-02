package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringsWithDuplicateCharacters {
    static void main() {
        List<String> lis = Arrays.asList("Sai", "Shiva", "Janjirala");
        List<String> ans = lis.stream().filter(s -> s.length() != s.chars().distinct().count()).collect(Collectors.toList());
        System.out.println(ans);
    }
}
