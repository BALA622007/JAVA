import java.util.Arrays;

/**
 * Question 6: Nested Grid Integrity Check
 * Compares nested Object[][] spreadsheet snapshots and computes a deep hash digest.
 */
public class Q06_NestedGridIntegrity {

    /**
     * Checks structural and deep value equality between two spreadsheet grids.
     *
     * @param a first spreadsheet grid
     * @param b second spreadsheet grid
     * @return {@code true} if both grids are deeply equal
     */
    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    /**
     * Computes a composite deep hash digest for caching a spreadsheet grid.
     *
     * @param grid spreadsheet grid
     * @return deep hash code of {@code grid}
     */
    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {
        Object[][] sheet1 = {
                {"Revenue", 1200, 99.5, new Object[]{"Q1", "Q2"}},
                {"Cost", 800, 40.25, new Object[]{1, 2}}
        };
        Object[][] sheet2 = {
                {new String("Revenue"), Integer.valueOf(1200), 99.5, new Object[]{"Q1", "Q2"}},
                {"Cost", 800, 40.25, new Object[]{1, 2}}
        };
        Object[][] sheetModified = {
                {"Revenue", 1200, 99.5, new Object[]{"Q1", "Q3"}},
                {"Cost", 800, 40.25, new Object[]{1, 2}}
        };

        boolean equal12 = areSheetsEqual(sheet1, sheet2);
        int digest1 = sheetDigest(sheet1);
        int digest2 = sheetDigest(sheet2);

        System.out.println("sheet1 == sheet2 (reference): " + (sheet1 == sheet2));
        System.out.println("areSheetsEqual(sheet1, sheet2): " + equal12);
        System.out.println("digest1=" + digest1 + ", digest2=" + digest2);
        System.out.println("areSheetsEqual(sheet1, sheetModified): " + areSheetsEqual(sheet1, sheetModified));

        if (!equal12 || digest1 != digest2 || areSheetsEqual(sheet1, sheetModified)) {
            throw new AssertionError("Deep equality or digest verification failed");
        }
        System.out.println("All nested grid integrity assertions passed.");
    }
}
