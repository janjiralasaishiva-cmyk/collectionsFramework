package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;
import java.util.stream.Stream;

//import java.util.*;
public class T1 {
    static void main() {
        List<Integer> lis = new ArrayList<>();
        lis.add(10);
        lis.add(20);
        lis.add(30);
        lis.add(40);
        lis.add(52);
//        lis.add(null);
        int sum = lis.stream().map(s -> (s + 10)).mapToInt(Integer::intValue).sum();
        System.out.println(sum);
        List<String> names = new ArrayList<>();
        names.add("Sai");
        names.add("Shiv");
        names.add(null);
        Stream<String> name = names.stream().filter(Objects::nonNull);
        name.forEach(System.out::println);
        IntStream len = names.stream().filter(Objects::nonNull).mapToInt(String::length);
        len.forEach(System.out::println);
    }
}
