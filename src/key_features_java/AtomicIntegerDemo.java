package key_features_java;

//imports
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;

public class AtomicIntegerDemo {

    public static void main(String[] args) {

        // Create AtomicInteger
        AtomicInteger ai = new AtomicInteger(10);

        // 1. get() and set()
        System.out.println("Initial value: " + ai.get());
        ai.set(20);
        System.out.println("After set(20): " + ai.get());

        // 2. compareAndSet()
        boolean casResult = ai.compareAndSet(20, 30);
        System.out.println("compareAndSet(20, 30): " + casResult + ", value: " + ai.get());

        // 3. weakCompareAndSet()
        boolean weakCas = ai.weakCompareAndSet(30, 40);
        System.out.println("weakCompareAndSet(30, 40): " + weakCas + ", value: " + ai.get());

        // 4. incrementAndGet() and getAndIncrement()
        System.out.println("incrementAndGet(): " + ai.incrementAndGet()); // 41
        System.out.println("getAndIncrement(): " + ai.getAndIncrement()); // returns 41
        System.out.println("After increment: " + ai.get());               // 42

        // 5. decrementAndGet() and getAndDecrement()
        System.out.println("decrementAndGet(): " + ai.decrementAndGet()); // 41
        System.out.println("getAndDecrement(): " + ai.getAndDecrement()); // returns 41
        System.out.println("After decrement: " + ai.get());               // 40

        // 6. addAndGet() and getAndAdd()
        System.out.println("addAndGet(5): " + ai.addAndGet(5));   // 45
        System.out.println("getAndAdd(10): " + ai.getAndAdd(10)); // returns 45
        System.out.println("After add: " + ai.get());             // 55

        // 7. getAndUpdate()
        IntUnaryOperator doubleOp = x -> x * 2;
        System.out.println("getAndUpdate(x->x*2): " + ai.getAndUpdate(x -> x * 2));
        System.out.println("After update: " + ai.get());

        // 8. updateAndGet()
        System.out.println("updateAndGet(x->x+3): " +
                ai.updateAndGet(x -> x + 3));

        // 9. getAndAccumulate()
        IntBinaryOperator sumOp = (x, y) -> x + y;
        System.out.println("getAndAccumulate(5, sum): " +
                ai.getAndAccumulate(5, sumOp));
        System.out.println("After accumulate: " + ai.get());

        // 10. accumulateAndGet()
        System.out.println("accumulateAndGet(10, sum): " +
                ai.accumulateAndGet(10, sumOp));

        // 11. lazySet()
        ai.lazySet(100);
        System.out.println("After lazySet(100): " + ai.get());

        // 12. Type conversion methods
        System.out.println("intValue(): " + ai.intValue());
        System.out.println("longValue(): " + ai.longValue());
        System.out.println("floatValue(): " + ai.floatValue());
        System.out.println("doubleValue(): " + ai.doubleValue());

        // 13. toString()
        System.out.println("toString(): " + ai.toString());
    }
}

