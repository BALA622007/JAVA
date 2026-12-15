import java.util.Arrays;

/**
 * Question 9: Bounded Insertion Point Lookup
 * Searches a sorted subrange [fromIndex, toIndex) of epoch timestamps and converts
 * negative binarySearch results into the exact insertion index.
 */
public class Q09_BoundedInsertionLookup {

    /**
     * Searches {@code timestamps[fromIndex .. toIndex - 1]} for {@code targetKey}.
     * If found, returns its index; otherwise returns the exact insertion index
     * within {@code [fromIndex, toIndex]} where {@code targetKey} belongs to maintain sort order.
     *
     * @param timestamps sorted epoch timestamps array
     * @param fromIndex  inclusive start index of the active partition
     * @param toIndex    exclusive end index of the active partition
     * @param targetKey  timestamp to find or insert
     * @return existing index if found, or insertion slot in {@code [fromIndex, toIndex]}
     */
    public static int findOrInsertionSlot(long[] timestamps, int fromIndex, int toIndex, long targetKey) {
        int index = Arrays.binarySearch(timestamps, fromIndex, toIndex, targetKey);
        return index >= 0 ? index : -(index + 1); // equivalently ~index
    }

    public static void main(String[] args) {
        // Active partition is indices [2, 6): {1000, 1020, 1050, 1090}
        long[] timestamps = {100, 200, 1000, 1020, 1050, 1090, 5000, 6000};

        int exact = findOrInsertionSlot(timestamps, 2, 6, 1050);
        int middleSlot = findOrInsertionSlot(timestamps, 2, 6, 1035);
        int beforePartition = findOrInsertionSlot(timestamps, 2, 6, 500);
        int afterPartition = findOrInsertionSlot(timestamps, 2, 6, 2000);

        System.out.println("Exact match (1050): " + exact);
        System.out.println("Insert between 1020 and 1050 (1035): " + middleSlot);
        System.out.println("Insert before partition (500): " + beforePartition);
        System.out.println("Insert after partition (2000): " + afterPartition);

        if (exact != 4 || middleSlot != 4 || beforePartition != 2 || afterPartition != 6) {
            throw new AssertionError("Insertion slot mismatch");
        }
        System.out.println("All bounded binary search assertions passed.");
    }
}
