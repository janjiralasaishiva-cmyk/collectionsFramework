package streams;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import static java.util.Map.Entry.comparingByKey;
import static java.util.Map.Entry.comparingByValue;

public class FindFreqOfCharsInString {
    static void main() {
        String str = "hello world";
        // includes spaces
//        Map<Character, Long> freqMap = str.chars()
//                .mapToObj(c -> (char) c)
//                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        // Compute frequency map without spaces
        Map<Character, Long> freqMap = str.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> c != ' ') // remove spaces
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        // Sort by character (key)
        Map<Character, Long> sortedByChar = freqMap.entrySet().stream()
                .sorted(comparingByKey())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new // preserves order
                ));

        System.out.println("Sorted by character: " + sortedByChar);

        // Sort by frequency (value)
        Map<Character, Long> sortedByFreq = freqMap.entrySet().stream()
                .sorted(Map.Entry.<Character, Long>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        System.out.println("Sorted by frequency: " + sortedByFreq);




        // Alternate Approach
//        String lex= "aacccb";
        List<Map.Entry<Character, Long>> sorted = str.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted((e1,e2)->e2.getKey().compareTo(e1.getKey()))
                .toList();
        System.out.println("Descending Order of Characters: "+sorted);
        List<Map.Entry<Character, Long>> sorts = str.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted((e1, e2) -> e1.getKey().compareTo(e2.getKey()))
                .toList();
        System.out.println("Asecending Order of Characters: "+sorts);


        // sorting based on Frequency of the values
        List<Map.Entry<Character, Long>> ascendFreq = str.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted((k1, k2) -> k2.getValue().compareTo(k1.getValue()))
                .toList();
        System.out.println("Ascending Order of Freq: "+ ascendFreq);

        // Sorting based on the Values descending
        List<Map.Entry<Character, Long>> res2 = str.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted((k1, k2) -> k2.getValue().compareTo(k1.getValue()))
                .toList();
        System.out.println("Descending Order of Freq: "+ res2);




        // To sort the key and values in different ways
        //1. Sorting based on the frequency then characters
        // Sort the Frequency first the sort the characters in descending order:
        List<Map.Entry<Character, Long>> result = str.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(
                        Map.Entry.<Character, Long>comparingByValue()             // primary: frequency ascending
                                .thenComparing(Map.Entry.<Character, Long>comparingByKey(Comparator.reverseOrder())) // secondary: character descending
                )
                .toList();
        System.out.println("Frequency in ascending order and descending Order of characters: "+ result);


        // Sort the frequency in ascending order and ascending order of characters
        List<Map.Entry<Character, Long>> result2 = str.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(
                        Map.Entry.<Character, Long>comparingByValue()             // primary: frequency ascending
                                .thenComparing(comparingByKey()) // secondary: character ascending
                )
                .toList();
        System.out.println("Frequency in ascending order and ascending Order of characters: "+ result2);


        //sort the frequency in descending order and characters in ascending order
        List<Map.Entry<Character, Long>> result3 = str.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(
                        Map.Entry.<Character, Long>comparingByValue(Comparator.reverseOrder())             // primary: frequency ascending
                                .thenComparing(Map.Entry.<Character, Long>comparingByKey()) // secondary: character descending
                )
                .toList();
        System.out.println("Frequency in descending order and ascending Order of characters: "+ result3);

        //sort the frequency in descending order and characters in descending order
        List<Map.Entry<Character, Long>> result4 = str.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(
                        Map.Entry.<Character, Long>comparingByValue(Comparator.reverseOrder())             // primary: frequency ascending
                                .thenComparing(Map.Entry.<Character, Long>comparingByKey(Comparator.reverseOrder())) // secondary: character descending
                )
                .toList();
        System.out.println("Frequency in descending order and descending Order of characters: "+ result4);











        //2. Sorting based on the characters first then frequency
        // Sort the character first the sort and then the frequency in descending order:
        List<Map.Entry<Character, Long>> res1 = str.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(
                        Map.Entry.<Character, Long>comparingByKey()             // primary: character ascending
                                .thenComparing(Map.Entry.<Character, Long>comparingByValue(Comparator.reverseOrder())) // secondary: frequency descending
                )
                .toList();
        System.out.println("characters in ascending order and descending Order of frequency: "+ res1);


        // Sort the characters in ascending order and ascending order of frequency
        List<Map.Entry<Character, Long>> ress2 = str.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(
                        Map.Entry.<Character, Long>comparingByKey()             // primary: character ascending
                                .thenComparing(comparingByValue()) // secondary: frequency ascending
                )
                .toList();
        System.out.println("Characters in ascending order and ascending Order of frequency: "+ ress2);


        //sort the characters in descending order and frequency in ascending order
        List<Map.Entry<Character, Long>> res3 = str.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(
                        Map.Entry.<Character, Long>comparingByKey(Comparator.reverseOrder())             // primary: character ascending
                                .thenComparing(Map.Entry.<Character, Long>comparingByValue()) // secondary: frequency descending
                )
                .toList();
        System.out.println("Characters in descending order and ascending Order of frequency: "+ res3);

        //sort the characters in descending order and frequency in descending order
        List<Map.Entry<Character, Long>> res4 = str.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(
                        Map.Entry.<Character, Long>comparingByKey(Comparator.reverseOrder())             // primary: character ascending
                                .thenComparing(Map.Entry.<Character, Long>comparingByValue(Comparator.reverseOrder())) // secondary: frequency descending
                )
                .toList();
        System.out.println("Characters in descending order and descending Order of frequency: "+ res4);








    }
}
