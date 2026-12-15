import java.util.Arrays;

/**
 * Question 3: First Divergent Packet Byte
 * Locates the exact byte offset where two replication frames diverge.
 */
public class Q03_FirstDivergentByte {

    /**
     * Finds the first byte index where {@code primary} and {@code replica} differ.
     *
     * <p><strong>Prefix behavior:</strong> When one array is a proper prefix of the other
     * (i.e., all bytes up to {@code Math.min(primary.length, replica.length)} match,
     * but one array has trailing bytes), {@link Arrays#mismatch(byte[], byte[])} returns
     * the length of the shorter array ({@code Math.min(primary.length, replica.length)}).
     * That index is the first position where the longer array has a byte and the shorter
     * array has already ended.
     *
     * @param primary primary node packet payload
     * @param replica replica node packet payload
     * @return zero-based index of first divergence, or {@code -1} if identical
     */
    public static int firstDiffIndex(byte[] primary, byte[] replica) {
        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {
        byte[] frameA = {0x01, 0x02, 0x03, 0x04};
        byte[] frameB = {0x01, 0x02, 0x03, 0x04};
        byte[] frameC = {0x01, 0x02, 0x7F, 0x04};
        byte[] prefix = {0x01, 0x02};

        int identical = firstDiffIndex(frameA, frameB);
        int midDiff = firstDiffIndex(frameA, frameC);
        int prefixDiff = firstDiffIndex(prefix, frameA);

        System.out.println("Identical frames: " + identical);
        System.out.println("Mid-payload divergence: " + midDiff);
        System.out.println("Prefix divergence (shorter length): " + prefixDiff);

        if (identical != -1 || midDiff != 2 || prefixDiff != 2) {
            throw new AssertionError("Unexpected mismatch result");
        }
        System.out.println("All packet mismatch assertions passed.");
    }
}
