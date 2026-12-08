
package days.day29;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * LeetCode 253 - Meeting Rooms II
 * Difficulty: Medium
 *
 * Given an array of meeting time intervals where
 * intervals[i] = [start, end], return the minimum
 * number of conference rooms required to hold
 * all meetings.
 *
 * A room can be reused immediately after a meeting ends.
 * Meetings that only touch at an endpoint
 * do not require separate rooms.
 *
 * Example 1:
 * Input: intervals = [[0,30],[5,10],[15,20]]
 * Output: 2
 *
 * Example 2:
 * Input: intervals = [[7,10],[2,4]]
 * Output: 1
 *
 * Example 3:
 * Input: intervals = [[1,5],[2,6],[3,7]]
 * Output: 3
 *
 * Constraints:
 * 1 <= intervals.length <= 10000
 * intervals[i].length == 2
 * 0 <= start < end <= 1000000
 *
 * Time complexity: O(n log n)
 * Space complexity: O(n)
 */
public class MeetingRoomsII {

    public static int minMeetingRooms(int[][] intervals) {

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        Queue<Integer> priorityQueue = new PriorityQueue<>();

        for (int[] interval : intervals) {
            if (!priorityQueue.isEmpty()
                    && interval[0] >= priorityQueue.peek()) {
                priorityQueue.poll();
            }

            priorityQueue.offer(interval[1]);
        }

        return priorityQueue.size();
    }

    public static void main(String[] args) {

        // Test 1: Standard example
        test(
                new int[][]{{0, 30}, {5, 10}, {15, 20}},
                2
        );

        // Test 2: Unsorted non-overlapping meetings
        test(
                new int[][]{{7, 10}, {2, 4}},
                1
        );

        // Test 3: Single meeting
        test(
                new int[][]{{1, 5}},
                1
        );

        // Test 4: All meetings overlap
        test(
                new int[][]{{1, 5}, {2, 6}, {3, 7}},
                3
        );

        // Test 5: Touching endpoints
        test(
                new int[][]{{1, 3}, {3, 5}, {5, 7}},
                1
        );

        // Test 6: Identical meetings
        test(
                new int[][]{{1, 5}, {1, 5}, {1, 5}},
                3
        );

        // Test 7: Nested meetings
        test(
                new int[][]{{1, 10}, {2, 9}, {3, 8}, {4, 7}},
                4
        );

        // Test 8: One long meeting and several short meetings
        test(
                new int[][]{{1, 10}, {2, 3}, {4, 5}, {6, 7}},
                2
        );

        // Test 9: Chain of overlapping meetings
        test(
                new int[][]{{1, 3}, {2, 4}, {3, 5}, {4, 6}},
                2
        );

        // Test 10: Same starting point
        test(
                new int[][]{{1, 3}, {1, 5}, {1, 7}},
                3
        );

        // Test 11: Same ending point
        test(
                new int[][]{{1, 5}, {2, 5}, {3, 5}, {5, 7}},
                3
        );

        // Test 12: Multiple rooms become available
        test(
                new int[][]{
                        {1, 3}, {1, 4}, {2, 5},
                        {6, 8}, {7, 9}
                },
                3
        );

        // Test 13: Unsorted meetings with multiple overlaps
        test(
                new int[][]{
                        {8, 12}, {1, 10}, {3, 5},
                        {4, 9}, {10, 15}
                },
                3
        );

        // Test 14: Boundary values
        test(
                new int[][]{
                        {0, 1000000},
                        {0, 1},
                        {1, 1000000}
                },
                2
        );

        // Test 15: Maximum input size
        int[][] largeInput = new int[10000][2];

        for (int i = 0; i < largeInput.length; i++) {
            largeInput[i][0] = 0;
            largeInput[i][1] = 1000000;
        }

        test(largeInput, 10000);

        // Test 16: Counterexample for sorting by end time
        test(
                new int[][]{{1, 4}, {2, 5}, {5, 6}, {4, 7}},
                2
        );

        System.out.println("All tests passed!");
    }

    private static void test(int[][] intervals, int expected) {
        String original = Arrays.deepToString(intervals);

        int actual = minMeetingRooms(intervals);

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
