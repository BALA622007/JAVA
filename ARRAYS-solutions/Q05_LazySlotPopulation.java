import java.util.Arrays;

/**
 * Question 5: Lazy Slot Population
 * Deterministically populates pre-allocated worker ID slots using sequential
 * or parallel generation depending on pool size.
 */
public class Q05_LazySlotPopulation {

    private static final int PARALLEL_THRESHOLD = 10_000;

    /**
     * Populates {@code workerIds} with deterministic IDs like {@code "worker-000"}.
     * Uses {@link Arrays#parallelSetAll} for arrays of length >= 10,000 and
     * {@link Arrays#setAll} for smaller arrays, with zero shared mutable state.
     *
     * @param workerIds pre-allocated destination array
     * @param prefix    immutable ID prefix (e.g., "worker")
     */
    public static void initWorkerIds(String[] workerIds, String prefix) {
        if (workerIds == null || prefix == null) {
            throw new IllegalArgumentException("workerIds and prefix must not be null");
        }
        if (workerIds.length >= PARALLEL_THRESHOLD) {
            Arrays.parallelSetAll(workerIds, i -> String.format("%s-%03d", prefix, i));
        } else {
            Arrays.setAll(workerIds, i -> String.format("%s-%03d", prefix, i));
        }
    }

    public static void main(String[] args) {
        String[] smallPool = new String[5];
        initWorkerIds(smallPool, "worker");
        System.out.println("Small pool: " + Arrays.toString(smallPool));

        String[] largePool = new String[10_000];
        initWorkerIds(largePool, "worker");
        System.out.println("Large pool first=" + largePool[0] + ", last=" + largePool[9_999]);

        if (!"worker-000".equals(smallPool[0]) || !"worker-004".equals(smallPool[4])) {
            throw new AssertionError("Small pool mismatch");
        }
        if (!"worker-000".equals(largePool[0]) || !"worker-9999".equals(largePool[9_999])) {
            throw new AssertionError("Large pool mismatch");
        }
        System.out.println("All worker ID assertions passed.");
    }
}
