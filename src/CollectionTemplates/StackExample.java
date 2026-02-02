package CollectionTemplates;

import java.util.Stack;

public class StackExample {
    public static void main() {
        Stack<Integer> st = new Stack<>();
        System.out.println(st.capacity()); // initial capacity is 10
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(10);
        System.out.println(st.capacity()); // when the 11th element is added the capacity would be 20 and when 21st element is added the capacity would be 40 and so on
        System.out.println(st.peek());
        st.pop();
        st.pop();
        System.out.println(st.peek());
        System.out.println(st.search(50));
        System.out.println(st.empty());
        System.out.println(st.size());
    }
}
