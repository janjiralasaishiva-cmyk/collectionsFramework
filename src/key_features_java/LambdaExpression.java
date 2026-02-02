package key_features_java;

public class LambdaExpression {
    static void main() {
        Temporary temp = () -> {
            System.out.println("Lambda implementation successful.");
        };
        temp.canFly();
    }
}
