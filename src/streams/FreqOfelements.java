package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FreqOfelements {
    static void main() {
                List<String> list = Arrays.asList(
                        "apple", "banana", "apple", "cherry", "banana", "apple"
                );
                List<Integer> lis = Arrays.asList(1, 2, 3, 4, 5, 6, 1, 2, 3 ,4);

                // Compute frequency map
                Map<String, Long> freqMap = list.stream()
                        .collect(Collectors.groupingBy(e -> e, Collectors.counting()));

                System.out.println("Frequency map: " + freqMap);
                // compute frequency map
                Map<Integer, Long> map = lis.stream().collect(Collectors.groupingBy(e -> e, Collectors.counting()));
                System.out.println("Frequnecy of Integer Values: " + map);
            }
}
