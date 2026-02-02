package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SpecificCharacter {
    static void main() {
        List<String> lis = Arrays.asList("Sai", "Shiva", "Krishn");
        List<String>count = lis.stream().filter(s -> s.contains(String.valueOf('a'))).collect(Collectors.toList());
        System.out.println(count);
    }
}
