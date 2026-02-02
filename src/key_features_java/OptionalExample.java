package key_features_java;
import java.util.*;
public class OptionalExample {
    public static void main() {
//        Optional<String> op = Optional.of("sai");
////        op = Optional.empty();
//        System.out.println(op.orElseThrow());
//
//        String str = op.orElseGet(() -> "Saishiva");;
//        System.out.println(str);
//        Optional<String> op1 = Optional.ofNullable(null);
//        String s = op.orElse("Default");
//        Optional<List<String>> opt = Optional.of(List.of("A", "B", "C"));
//        List<String> lis = opt.orElse(List.of("Default"));
//        System.out.println(s);
//        System.out.println(op+" "+op1);
//        System.out.println(opt);
//        for(String ss : lis)
//            System.out.println(ss);
//        Optional<List<String>> optList = Optional.empty();
//        System.out.println(optList.isEmpty());
////        optList = Optional.of(List.of("Sai", "Shiva"));
//        optList.ifPresent(System.out::println);
//        optList.ifPresentOrElse(
//                list -> System.out.println(list),  // Consumer<List<String>>
//                () -> System.out.println("Optional is Empty")  // Runnable
//        );

//        List<String> st = optList.get();
//        List<String>res = optList.orElse(List.of("Default"));
//        System.out.println(st.toString());
//        System.out.println(optList.isEmpty());
//        Optional<Integer> o = Optional.of(1);
//        int x = o.get();
//        System.out.println(x);

        Optional<Integer> op = Optional.of(10);
        System.out.println(op.filter(v -> v > 10));
        Optional<Integer>x = op.map(Integer::intValue);
        System.out.println(x);
    }
}
