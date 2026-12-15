import java.util.Arrays;

/**
 * Question 1: Log Window Slice & Padding
 * Extracts a slice [start, end) from a sensor sample buffer, padding any slots
 * extending past samples.length with 0.0 (or a custom sentinel).
 */
public class Q01_LogWindowSlice {

    /**
     * Extracts elements from index {@code start} (inclusive) to {@code end} (exclusive).
     * Tail slots beyond {@code samples.length} are padded with {@code 0.0}.
     *
     * @param samples source sensor readings
     * @param start   inclusive start index (must satisfy 0 <= start <= end)
     * @param end     exclusive end index
     * @return extracted window of length {@code end - start}
     * @throws IllegalArgumentException if {@code samples} is null, {@code start < 0}, or {@code start > end}
     */
    public static double[] extractWindow(double[] samples, int start, int end) {
        if (samples == null || start < 0 || start > end) {
            throw new IllegalArgumentException(
                    "Invalid window bounds: start=" + start + ", end=" + end);
        }
        // Arrays.copyOfRange requires from <= original.length.
        // If start >= samples.length, the entire requested range is out-of-bounds tail padding.
        if (start >= samples.length) {
            return new double[end - start];
        }
        // Arrays.copyOfRange automatically pads indices >= samples.length with 0.0.
        return Arrays.copyOfRange(samples, start, end);
    }

    /**
     * Overload supporting a custom sentinel value (e.g., -1.0 for normalized streams)
     * for missing tail slots past {@code samples.length}.
     */
    public static double[] extractWindow(double[] samples, int start, int end, double sentinel) {
        double[] window = extractWindow(samples, start, end);
        int validCount = Math.max(0, Math.min(samples.length, end) - start);
        if (validCount < window.length) {
            Arrays.fill(window, validCount, window.length, sentinel);
        }
        return window;
    }

    public static void main(String[] args) {
        double[] samples = {12.5, 14.0, 15.5, 13.0};

        // Normal slice within bounds
        double[] normal = extractWindow(samples, 1, 3);
        System.out.println("Normal [1, 3): " + Arrays.toString(normal));

        // Extended slice padded with 0.0
        double[] paddedZero = extractWindow(samples, 2, 7);
        System.out.println("Padded 0.0 [2, 7): " + Arrays.toString(paddedZero));

        // Extended slice padded with -1.0 sentinel
        double[] paddedSentinel = extractWindow(samples, 2, 7, -1.0);
        System.out.println("Padded -1.0 [2, 7): " + Arrays.toString(paddedSentinel));

        // Entirely past end of samples
        double[] allPadded = extractWindow(samples, 5, 8);
        System.out.println("Past end [5, 8): " + Arrays.toString(allPadded));

        // Validation check
        try {
            extractWindow(samples, -1, 2);
            throw new AssertionError("Expected IllegalArgumentException for negative start");
        } catch (IllegalArgumentException expected) {
            System.out.println("Caught expected exception: " + expected.getMessage());
        }

        try {
            extractWindow(samples, 3, 1);
            throw new AssertionError("Expected IllegalArgumentException for start > end");
        } catch (IllegalArgumentException expected) {
            System.out.println("Caught expected exception: " + expected.getMessage());
        }
    }
}
