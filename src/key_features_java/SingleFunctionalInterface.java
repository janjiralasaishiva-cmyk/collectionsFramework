package key_features_java;

import java.util.*;

public class SingleFunctionalInterface {
    static void main() {
        Deploy d = () -> {
            System.out.println("This is display method.");
        };
        d.display();
    }
}
