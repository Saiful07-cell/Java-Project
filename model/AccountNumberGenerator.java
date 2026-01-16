import java.util.concurrent.atomic.AtomicLong;

public class AccountNumberGenerator {
    private static final AtomicLong counter = new AtomicLong(System.currentTimeMillis() % 1000000);

    public static String generate() {
        long id = counter.incrementAndGet();
        return String.format("AC%08d", id);
    }
}
