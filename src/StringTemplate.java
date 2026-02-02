import static java.lang.StringTemplate.STR;
import static java.lang.StringTemplate.RAW;
import static java.util.FormatProcessor.FMT;

public class StringTemplate {
    public static void main(String[] args) {
        int a = 9;
        int b = 8;

        String result = STR."\{a} + \{b} = \{a + b}";
        System.out.println(result);

        String format = FMT."%d\{a} + %d\{b} = %d\{a + b}";
        System.out.println(format);

        var st = RAW."\{a} + \{b} = \{a + b}";
        System.out.println(st);
    }
}
