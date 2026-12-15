import java.util.Arrays;
import java.util.List;

/**
 * Question 10: Fixed-View Mutation Guardrail
 * Resets a shift roster array using Arrays.fill and exposes a fixed-size
 * List<String> view backed by the array.
 */
public class Q10_FixedViewGuardrail {

    /**
     * Fills every slot of {@code roster} with {@code defaultRole} and returns
     * a fixed-size {@link List} view backed by {@code roster}.
     *
     * @param roster      backing roster array
     * @param defaultRole default role string (e.g., "OPEN")
     * @return fixed-size list view backed by {@code roster}
     * @throws IllegalArgumentException if {@code roster} is null
     */
    public static List<String> resetShiftRoster(String[] roster, String defaultRole) {
        if (roster == null) {
            throw new IllegalArgumentException("roster must not be null");
        }
        Arrays.fill(roster, defaultRole);
        return Arrays.asList(roster);
    }

    public static void main(String[] args) {
        String[] roster = {"LEAD", "CASHIER", "STOCK"};
        List<String> fixedView = resetShiftRoster(roster, "OPEN");

        System.out.println("After reset: " + fixedView);
        if (!"OPEN".equals(roster[0]) || !"OPEN".equals(roster[1]) || !"OPEN".equals(roster[2])) {
            throw new AssertionError("Arrays.fill did not reset all slots");
        }

        // Updating via fixedView mutates the backing roster array at the same index
        fixedView.set(1, "SUPERVISOR");
        System.out.println("After fixedView.set(1, \"SUPERVISOR\"): roster=" + Arrays.toString(roster));
        if (!"SUPERVISOR".equals(roster[1])) {
            throw new AssertionError("List.set did not propagate to backing array");
        }

        // Structural mutation (add/remove) throws UnsupportedOperationException
        try {
            fixedView.add("EXTRA");
            throw new AssertionError("Expected UnsupportedOperationException on list.add(...)");
        } catch (UnsupportedOperationException expected) {
            System.out.println("Caught expected exception on add: " + expected.getClass().getSimpleName());
        }

        try {
            fixedView.remove(0);
            throw new AssertionError("Expected UnsupportedOperationException on list.remove(...)");
        } catch (UnsupportedOperationException expected) {
            System.out.println("Caught expected exception on remove: " + expected.getClass().getSimpleName());
        }

        System.out.println("All fixed-view guardrail assertions passed.");
    }
}
