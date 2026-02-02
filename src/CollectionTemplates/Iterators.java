package CollectionTemplates;

import java.util.*;

public class Iterators {
    public static void main(String[] args) {
        List<Integer> lis = new ArrayList<>(Arrays.asList(1, 2, 3));
        // Forward Iteration
    //  Usecase - 1
    //  Iterator<Integer> it = lis.iterator();
        //USecase - 2
        ListIterator<Integer> itr = lis.listIterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        //Backward Iteration
        // Usecase - 1
//        Iterator<Integer> it = lis.iterator();
        ListIterator<Integer> it = lis.listIterator(lis.size());
        while(it.hasPrevious()){
            System.out.println(it.previous());
        }
    }
}
