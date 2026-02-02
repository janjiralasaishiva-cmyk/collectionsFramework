package streams;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ShortString {
    static void main() {
        List<String> lis = List.of("Sai","Shiva", "shiva", "Abi", "Ann");
        Optional<String> res = lis.stream()
                .max(Comparator.comparingInt(String::length));
        String l = res.get();
        System.out.println(l);
    }
}
