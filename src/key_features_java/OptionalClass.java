package key_features_java;

import java.util.Optional;

public class OptionalClass {
    public static void main(String[] args) {
        // Example 1: Creating Optional
        Optional<String> optionalValue = Optional.of("Hello Optional");
        System.out.println("Value: " + optionalValue.get()); // Prints: Hello Optional

        // Example 2: Optional.ofNullable (handles null safely)
        Optional<String> nullableValue = Optional.ofNullable(null);
        System.out.println("Is value present? " + nullableValue.isPresent()); // false

        // Example 3: Providing default value
        String result = nullableValue.orElse("Default Value");
        System.out.println("Result: " + result); // Prints: Default Value

        // Example 4: Using orElseGet (lazy default)
        String lazyResult = nullableValue.orElseGet(() -> "Generated Default");
        System.out.println("Lazy Result: " + lazyResult);

        // Example 5: Throw exception if value is missing
        try {
            String mustHaveValue = nullableValue.orElseThrow(() -> new RuntimeException("Value missing!"));
        } catch (RuntimeException e) {
            System.out.println(e.getMessage()); // Prints: Value missing!
        }

        // Example 6: Functional style with map and ifPresent
        optionalValue.map(String::toUpperCase)
                .ifPresent(val -> System.out.println("Uppercase: " + val));
        // Example 7: Providing default value
        String res = nullableValue.orElse(null);
        System.out.println("Result: " + res);
    }
}

