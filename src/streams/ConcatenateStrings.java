package streams;

import java.util.List;
import java.util.stream.Collectors;

public class ConcatenateStrings {
    static void main() {
        List<String> lis = List.of("Janjirala", "Sai", "shiva");
        String res = lis.stream().collect(Collectors.joining());
        System.out.println(res);
    }
}
