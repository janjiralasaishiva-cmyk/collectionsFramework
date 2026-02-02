package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SeperateStringsWithComma {
    static void main() {
        List<String> lis = Arrays.asList("Janjirala", "Sai", "shiva");
        String res = lis.stream().collect(Collectors.joining(","));
        System.out.println(res);
    }
}
