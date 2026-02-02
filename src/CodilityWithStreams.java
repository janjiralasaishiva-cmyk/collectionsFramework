import java.util.*;
import java.util.stream.*;

public class CodilityWithStreams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        String result = solveWithStreams(s);
        System.out.println(result);
    }

    static String solveWithStreams(String s) {
        int n = s.length();
        if (n <= 1) return s;

        // Find the first position where the order decreases
        OptionalInt pos = IntStream.range(0, n - 1)
                .filter(i -> s.charAt(i) > s.charAt(i + 1))
                .findFirst();

        if (pos.isPresent()) {
            int i = pos.getAsInt();
            // Remove the violating character s[i]
            return s.substring(0, i) + s.substring(i + 1);
        } else {
            // Already non-decreasing; return as-is
            return s.substring(0, n - 1);
        }
    }
}

