
package days.day28;

import java.util.Arrays;
import java.util.Comparator;

/**
 * LeetCode 435 - Non-overlapping Intervals
 * Difficulty: Medium
 *
 * Given an array of intervals where
 * intervals[i] = [start, end],
 * return the minimum number of intervals
 * you need to remove to make the rest
 * of the intervals non-overlapping.
 *
 * Intervals that only touch at an endpoint
 * are considered non-overlapping.
 *
 * Example 1:
 * Input: [[1,2],[2,3],[3,4],[1,3]]
 * Output: 1
 *
 * Example 2:
 * Input: [[1,2],[1,2],[1,2]]
 * Output: 2
 *
 * Example 3:
 * Input: [[1,2],[2,3]]
 * Output: 0
 *
 * Constraints:
 * 1 <= intervals.length <= 100000
 * intervals[i].length == 2
 * -50000 <= start < end <= 50000
 *
 * Time complexity: O(n log n)
 * Auxiliary space: O(1), excluding sorting.
 */
public class NonOverlappingIntervals {

    public static int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));

        int removed = 0;
        int lastEnd = Integer.MIN_VALUE;

        for (int[] interval : intervals) {
            if (interval[0] < lastEnd) {
                removed++;
            } else {
                lastEnd = interval[1];
            }
        }

        return removed;
    }

    public static void main(String[] args) {

        // Test 1: Standard example
        test(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}}, 1);

        // Test 2: Identical intervals
        test(new int[][]{{1, 2}, {1, 2}, {1, 2}}, 2);

        // Test 3: Touching endpoints
        test(new int[][]{{1, 2}, {2, 3}}, 0);

        // Test 4: Single interval
        test(new int[][]{{1, 5}}, 0);

        // Test 5: Unsorted non-overlapping intervals
        test(new int[][]{{5, 7}, {1, 3}, {3, 5}}, 0);

        // Test 6: All intervals overlap
        test(new int[][]{{1, 5}, {2, 6}, {3, 7}, {4, 8}}, 3);

        // Test 7: One large interval contains several others
        test(new int[][]{{1, 10}, {2, 3}, {4, 5}, {6, 7}}, 1);

        // Test 8: Negative intervals
        test(new int[][]{{-5, -3}, {-4, -2}, {-2, 0}}, 1);

        // Test 9: Chain of overlapping intervals
        test(new int[][]{{1, 3}, {2, 4}, {3, 5}, {4, 6}}, 2);

        // Test 10: Same starting point
        test(new int[][]{{1, 10}, {1, 5}, {1, 2}, {2, 3}}, 2);

        // Test 11: Same ending point
        test(new int[][]{{1, 5}, {2, 5}, {3, 5}, {5, 7}}, 2);

        // Test 12: Multiple independent conflicts
        test(new int[][]{
                {1, 3}, {2, 4},
                {5, 7}, {6, 8},
                {9, 11}
        }, 2);

        // Test 13: Nested intervals
        test(new int[][]{{1, 10}, {2, 9}, {3, 8}, {4, 7}}, 3);

        // Test 14: Boundary values
        test(new int[][]{
                {-50000, 0},
                {0, 50000},
                {-50000, 50000}
        }, 1);

        // Test 15: Maximum input size
        int[][] largeInput = new int[100000][2];

        for (int i = 0; i < largeInput.length; i++) {
            largeInput[i][0] = 0;
            largeInput[i][1] = 1;
        }

        test(largeInput, 99999);

        System.out.println("All tests passed!");
    }

    private static void test(int[][] intervals, int expected) {
        String original = Arrays.deepToString(intervals);

        int actual = eraseOverlapIntervals(intervals);

        if (actual != expected) {
            throw new AssertionError(
                    "Test failed for input: " + original
                            + "\nExpected: " + expected
                            + "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}
