import java.util.Arrays;

/**
 * Question 7: Unsigned Protocol Header Comparison
 * Compares raw byte[] headers treating bytes 0x80..0xFF (128..255) as unsigned octets.
 */
public class Q07_UnsignedHeaderComparison {

    /**
     * Lexicographically compares {@code left} and {@code right} treating each byte
     * as unsigned (0..255).
     *
     * @param left  left protocol header bytes
     * @param right right protocol header bytes
     * @return negative if left < right, 0 if equal, positive if left > right
     */
    public static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }

    private static void assertCondition(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void main(String[] args) {
        byte[] header200 = {(byte) 200};
        byte[] header50 = {(byte) 50};
        byte[] header127 = {(byte) 127};
        byte[] header200Copy = {(byte) 0xC8};

        int cmp200vs50 = compareUnsignedHeaders(header200, header50);
        int cmp200vs127 = compareUnsignedHeaders(header200, header127);
        int cmp50vs200 = compareUnsignedHeaders(header50, header200);
        int cmpEqual = compareUnsignedHeaders(header200, header200Copy);

        // Unit-style assertions (also run via `java -ea` or direct execution)
        assertCondition(cmp200vs50 > 0, "Expected {(byte) 200} > {(byte) 50}");
        assertCondition(cmp200vs127 > 0, "Expected {(byte) 200} > {(byte) 127}");
        assertCondition(cmp50vs200 < 0, "Expected {(byte) 50} < {(byte) 200}");
        assertCondition(cmpEqual == 0, "Expected {(byte) 200} == {(byte) 0xC8}");

        // Multi-byte header check: 0x01 0xFF (255) > 0x01 0x7F (127)
        assertCondition(
                compareUnsignedHeaders(new byte[]{0x01, (byte) 0xFF}, new byte[]{0x01, 0x7F}) > 0,
                "Expected [0x01, 0xFF] > [0x01, 0x7F]");

        System.out.println("compareUnsigned({200}, {50}) = " + cmp200vs50);
        System.out.println("compareUnsigned({200}, {127}) = " + cmp200vs127);
        System.out.println("All unsigned header assertions passed.");
    }
}
