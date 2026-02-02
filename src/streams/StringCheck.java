package streams;

import java.util.Arrays;
import java.util.List;

public class StringCheck {
    static void main() {
        List<String> lis = Arrays.asList("Sai", "shiva", "janjirala");
        String target = "shiva";
        boolean containsString = lis.stream()
                .anyMatch(s -> s.equals(target));
        System.out.println(containsString);
    }
}
