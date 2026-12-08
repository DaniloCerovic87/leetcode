
package days.day28;

import java.util.Arrays;
import java.util.Comparator;

/**
 * LeetCode 252 - Meeting Rooms
 * Difficulty: Easy
 *
 * Given an array of meeting time intervals
 * where intervals[i] = [start, end],
 * determine if a person could attend all meetings.
 *
 * Return true if no meetings overlap,
 * otherwise return false.
 *
 * Meetings that only touch at an endpoint
 * are considered non-overlapping.
 *
 * Example 1:
 * Input: [[0,30],[5,10],[15,20]]
 * Output: false
 *
 * Example 2:
 * Input: [[7,10],[2,4]]
 * Output: true
 *
 * Constraints:
 * 0 <= intervals.length <= 10000
 * intervals[i].length == 2
 * 0 <= start < end <= 1000000
 *
 * Time complexity: O(n log n)
 * Auxiliary space: O(1), excluding sorting.
 */
public class MeetingRooms {

    public static boolean canAttendMeetings(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(i -> i[1]));

        int lastEnd = 0;

        for (int[] interval : intervals) {
            if (interval[0] < lastEnd) {
                return false;
            } else {
                lastEnd = interval[1];
            }
        }

        return true;
    }

    public static void main(String[] args) {

        // Test 1: Overlapping meetings
        test(new int[][]{{0, 30}, {5, 10}, {15, 20}}, false);

        // Test 2: Unsorted non-overlapping meetings
        test(new int[][]{{7, 10}, {2, 4}}, true);

        // Test 3: Empty input
        test(new int[][]{}, true);

        // Test 4: Single meeting
        test(new int[][]{{1, 5}}, true);

        // Test 5: Touching endpoints
        test(new int[][]{{1, 3}, {3, 5}, {5, 7}}, true);

        // Test 6: Identical meetings
        test(new int[][]{{1, 5}, {1, 5}}, false);

        // Test 7: Nested meetings
        test(new int[][]{{1, 10}, {2, 3}}, false);

        // Test 8: Partial overlap
        test(new int[][]{{1, 5}, {4, 8}}, false);

        // Test 9: Reverse order
        test(new int[][]{{8, 10}, {4, 6}, {1, 3}}, true);

        // Test 10: Overlap at the end
        test(new int[][]{{1, 2}, {3, 5}, {4, 6}}, false);

        // Test 11: Same starting point
        test(new int[][]{{1, 3}, {1, 5}}, false);

        // Test 12: Same ending point
        test(new int[][]{{1, 5}, {3, 5}}, false);

        // Test 13: Boundary values
        test(new int[][]{{0, 1}, {1, 1000000}}, true);

        // Test 14: Multiple unsorted meetings
        test(new int[][]{
                {10, 15}, {0, 5}, {20, 25}, {5, 10}
        }, true);

        // Test 15: Maximum input size
        int[][] largeInput = new int[10000][2];

        for (int i = 0; i < largeInput.length; i++) {
            largeInput[i][0] = i * 2;
            largeInput[i][1] = i * 2 + 1;
        }

        test(largeInput, true);

        System.out.println("All tests passed!");
    }

    private static void test(int[][] intervals, boolean expected) {
        String original = Arrays.deepToString(intervals);

        boolean actual = canAttendMeetings(intervals);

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
