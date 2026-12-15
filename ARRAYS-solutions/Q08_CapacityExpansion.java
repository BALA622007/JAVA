import java.util.Arrays;

/**
 * Question 8: Capacity Expansion Without Losing Tail State
 * Expands a dynamic Event[] backing array while preserving existing elements
 * and leaving newly allocated tail slots as null.
 */
public class Q08_CapacityExpansion {

    /**
     * Minimal event type for the dynamic event queue.
     */
    public static class Event {
        private final String name;

        public Event(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return "Event(" + name + ")";
        }
    }

    /**
     * Grows {@code current} to {@code newCapacity} using {@link Arrays#copyOf},
     * preserving indices {@code 0 .. current.length - 1} and filling new slots with {@code null}.
     *
     * @param current     existing backing array
     * @param newCapacity target capacity (must be >= current.length)
     * @return expanded {@code Event[]} array
     * @throws IllegalArgumentException if {@code current} is null or {@code newCapacity < current.length}
     */
    public static Event[] growQueue(Event[] current, int newCapacity) {
        if (current == null) {
            throw new IllegalArgumentException("current array must not be null");
        }
        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                    "newCapacity (" + newCapacity + ") must be >= current.length (" + current.length + ")");
        }
        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {
        Event[] queue = {new Event("LOGIN"), new Event("CLICK")};
        Event[] expanded = growQueue(queue, queue.length * 2);

        System.out.println("Original: " + Arrays.toString(queue));
        System.out.println("Expanded: " + Arrays.toString(expanded));

        if (expanded.length != 4
                || expanded[0] != queue[0]
                || expanded[1] != queue[1]
                || expanded[2] != null
                || expanded[3] != null) {
            throw new AssertionError("Queue expansion verification failed");
        }

        try {
            growQueue(queue, 1);
            throw new AssertionError("Expected IllegalArgumentException when shrinking capacity");
        } catch (IllegalArgumentException expected) {
            System.out.println("Caught expected exception: " + expected.getMessage());
        }
        System.out.println("All queue expansion assertions passed.");
    }
}
