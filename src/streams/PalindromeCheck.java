package streams;

import java.util.stream.IntStream;

public class PalindromeCheck {
    static void main() {
        String s = "Madam";
        String st = s.toLowerCase();
        int n = s.length();
        boolean val = IntStream.range(0, n / 2).allMatch(i -> st.charAt(i) == st.charAt(n - i - 1));
        System.out.println(val);
    }
}
