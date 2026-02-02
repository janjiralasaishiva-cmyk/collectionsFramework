import java.util.Arrays;
import java.util.List;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.*;
import java.util.stream.Collectors;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
//    IO.println(String.format("Hello and welcome!"));
//
//    for (int i = 1; i <= 5; i++) {
//        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//        IO.println("i = " + i);
//    }
    int[] arr = {1, 2, 3, 4, 5};
    List<Integer> lis = Arrays.stream(arr).boxed().toList();
    System.out.println(lis);

    List<Integer> list = List.of(1, 2, 3);

    int[] ans = list.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    for(int i : ans)
        System.out.println(i);

}
