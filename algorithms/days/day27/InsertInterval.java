
package days.day27;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 57 - Insert Interval
 * Difficulty: Medium
 *
 * You are given an array of non-overlapping intervals
 * where intervals[i] = [start, end].
 *
 * The intervals are sorted in ascending order by start.
 *
 * You are also given a new interval:
 * newInterval = [start, end].
 *
 * Insert newInterval into intervals such that:
 *
 * - The resulting intervals remain sorted by start.
 * - No two intervals overlap.
 * - Overlapping intervals are merged when necessary.
 *
 * Return the resulting array of intervals.
 *
 * You do not need to modify the input array in-place.
 * You may create a new array or use a list.
 *
 * Intervals sharing an endpoint are considered overlapping.
 *
 * Example 1:
 * Input: intervals = [[1,3],[6,9]]
 *        newInterval = [2,5]
 * Output: [[1,5],[6,9]]
 *
 * Example 2:
 * Input: intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]]
 *        newInterval = [4,8]
 * Output: [[1,2],[3,10],[12,16]]
 *
 * Constraints:
 * 0 <= intervals.length <= 10000
 * intervals[i].length == 2
 * 0 <= start <= end <= 100000
 * intervals are sorted by start and do not overlap.
 * newInterval.length == 2
 * 0 <= newInterval[0] <= newInterval[1] <= 100000
 *
 * Approach: Linear Scan (Three Phases)
 *
 * Time complexity: O(n)
 * Space complexity: O(n)
 */
public class InsertInterval {

    public static int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();

        int i = 0;

        // Before
        while (i < intervals.length && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]);
            i++;
        }

        // Merge
        int start = newInterval[0];
        int end = newInterval[1];

        while (i < intervals.length && end >= intervals[i][0]) {
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }

        result.add(new int[]{start, end});

        // After
        while (i < intervals.length) {
            result.add(intervals[i]);
            i++;
        }

        return result.toArray(int[][]::new);
    }

    public static void main(String[] args) {

        // Test 1: Standard example
        test(
                new int[][]{{1, 3}, {6, 9}},
                new int[]{2, 5},
                new int[][]{{1, 5}, {6, 9}}
        );

        // Test 2: Merge multiple intervals
        test(
                new int[][]{
                        {1, 2}, {3, 5}, {6, 7},
                        {8, 10}, {12, 16}
                },
                new int[]{4, 8},
                new int[][]{{1, 2}, {3, 10}, {12, 16}}
        );

        // Test 3: Empty input
        test(
                new int[][]{},
                new int[]{2, 5},
                new int[][]{{2, 5}}
        );

        // Test 4: Insert before all intervals
        test(
                new int[][]{{5, 7}, {9, 12}},
                new int[]{1, 3},
                new int[][]{{1, 3}, {5, 7}, {9, 12}}
        );

        // Test 5: Insert after all intervals
        test(
                new int[][]{{1, 3}, {5, 7}},
                new int[]{9, 12},
                new int[][]{{1, 3}, {5, 7}, {9, 12}}
        );

        // Test 6: Insert between intervals without overlap
        test(
                new int[][]{{1, 2}, {6, 8}},
                new int[]{3, 5},
                new int[][]{{1, 2}, {3, 5}, {6, 8}}
        );

        // Test 7: New interval fully contained
        test(
                new int[][]{{1, 10}},
                new int[]{3, 5},
                new int[][]{{1, 10}}
        );

        // Test 8: New interval contains all existing intervals
        test(
                new int[][]{{2, 3}, {5, 7}, {9, 10}},
                new int[]{1, 12},
                new int[][]{{1, 12}}
        );

        // Test 9: Shared endpoint on the right
        test(
                new int[][]{{1, 2}},
                new int[]{2, 3},
                new int[][]{{1, 3}}
        );

        // Test 10: Shared endpoint on the left
        test(
                new int[][]{{3, 5}},
                new int[]{1, 3},
                new int[][]{{1, 5}}
        );

        // Test 11: Bridge two intervals
        test(
                new int[][]{{1, 3}, {5, 7}},
                new int[]{3, 5},
                new int[][]{{1, 7}}
        );

        // Test 12: Identical interval
        test(
                new int[][]{{1, 3}, {5, 7}},
                new int[]{5, 7},
                new int[][]{{1, 3}, {5, 7}}
        );

        // Test 13: Single-point interval without overlap
        test(
                new int[][]{{1, 3}, {5, 7}},
                new int[]{4, 4},
                new int[][]{{1, 3}, {4, 4}, {5, 7}}
        );

        // Test 14: Merge middle intervals only
        test(
                new int[][]{
                        {1, 2}, {4, 6}, {8, 10}, {12, 14}
                },
                new int[]{5, 9},
                new int[][]{{1, 2}, {4, 10}, {12, 14}}
        );

        // Test 15: Maximum input size
        int[][] largeInput = new int[10000][2];

        for (int i = 0; i < largeInput.length; i++) {
            largeInput[i][0] = i * 3;
            largeInput[i][1] = i * 3 + 1;
        }

        test(
                largeInput,
                new int[]{0, 100000},
                new int[][]{{0, 100000}}
        );

        System.out.println("All tests passed!");
    }

    private static void test(
            int[][] intervals,
            int[] newInterval,
            int[][] expected
    ) {
        String originalIntervals = Arrays.deepToString(intervals);
        String originalNewInterval = Arrays.toString(newInterval);

        int[][] actual = insert(intervals, newInterval);

        if (!Arrays.deepEquals(actual, expected)) {
            throw new AssertionError(
                    "Test failed for input: "
                            + originalIntervals
                            + "\nNew interval: "
                            + originalNewInterval
                            + "\nExpected: "
                            + Arrays.deepToString(expected)
                            + "\nActual: "
                            + Arrays.deepToString(actual)
            );
        }

        System.out.println("Test passed.");
    }
}
