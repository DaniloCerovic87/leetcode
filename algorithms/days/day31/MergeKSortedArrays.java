
package days.day31;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Merge K Sorted Arrays
 * Difficulty: Medium
 *
 * Given k integer arrays sorted in non-decreasing order,
 * merge them into a single sorted array.
 *
 * The input arrays may have different lengths.
 * Some arrays may be empty.
 * Duplicate values must be preserved.
 *
 * Example 1:
 * Input: arrays = [[1,4,7],[2,5,8],[3,6,9]]
 * Output: [1,2,3,4,5,6,7,8,9]
 *
 * Example 2:
 * Input: arrays = [[1,3,5],[2,4],[6,7,8,9]]
 * Output: [1,2,3,4,5,6,7,8,9]
 *
 * Example 3:
 * Input: arrays = [[],[1,2],[],[3]]
 * Output: [1,2,3]
 *
 * Constraints:
 * 0 <= k <= 10000
 * 0 <= arrays[i].length <= 10000
 * 0 <= total number of elements <= 100000
 * -100000 <= arrays[i][j] <= 100000
 * Each input array is sorted in non-decreasing order.
 *
 * Time complexity: O(k + N log(k + 1))
 * Space complexity: O(k), excluding the result.
 *
 * N - total number of elements
 * k - number of input arrays
 */
public class MergeKSortedArrays {

    public static int[] mergeKSortedArrays(int[][] arrays) {

        Queue<int[]> queue = new PriorityQueue<>(
                Comparator.comparingInt(a -> arrays[a[0]][a[1]])
        );

        int totalLength = 0;

        for (int i = 0; i < arrays.length; i++) {
            int length = arrays[i].length;

            if (length == 0) {
                continue;
            }

            totalLength += length;

            queue.offer(new int[]{i, 0});
        }

        int[] result = new int[totalLength];
        int index = 0;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();

            result[index] = arrays[current[0]][current[1]];
            index++;

            if (current[1] + 1 < arrays[current[0]].length) {
                queue.offer(
                        new int[]{current[0], current[1] + 1}
                );
            }
        }

        return result;
    }

    public static void main(String[] args) {

        // Test 1: Standard example
        test(
                new int[][]{
                        {1, 4, 7},
                        {2, 5, 8},
                        {3, 6, 9}
                },
                new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}
        );

        // Test 2: Arrays with different lengths
        test(
                new int[][]{
                        {1, 3, 5},
                        {2, 4},
                        {6, 7, 8, 9}
                },
                new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}
        );

        // Test 3: Single array
        test(
                new int[][]{{1, 2, 3, 4}},
                new int[]{1, 2, 3, 4}
        );

        // Test 4: No arrays
        test(
                new int[][]{},
                new int[]{}
        );

        // Test 5: All arrays are empty
        test(
                new int[][]{{}, {}, {}},
                new int[]{}
        );

        // Test 6: Empty and non-empty arrays
        test(
                new int[][]{
                        {},
                        {1, 2},
                        {},
                        {3}
                },
                new int[]{1, 2, 3}
        );

        // Test 7: Duplicate elements
        test(
                new int[][]{
                        {1, 2, 2},
                        {2, 3},
                        {1, 3, 3}
                },
                new int[]{1, 1, 2, 2, 2, 3, 3, 3}
        );

        // Test 8: Negative numbers
        test(
                new int[][]{
                        {-10, -5, -1},
                        {-8, -3},
                        {-7, -2}
                },
                new int[]{-10, -8, -7, -5, -3, -2, -1}
        );

        // Test 9: Positive, negative and zero values
        test(
                new int[][]{
                        {-5, 0, 5},
                        {-3, 2, 8},
                        {-1, 0, 10}
                },
                new int[]{-5, -3, -1, 0, 0, 2, 5, 8, 10}
        );

        // Test 10: Single-element arrays
        test(
                new int[][]{
                        {9},
                        {3},
                        {7},
                        {1},
                        {5}
                },
                new int[]{1, 3, 5, 7, 9}
        );

        // Test 11: Non-overlapping value ranges
        test(
                new int[][]{
                        {10, 11, 12},
                        {1, 2, 3},
                        {5, 6, 7}
                },
                new int[]{1, 2, 3, 5, 6, 7, 10, 11, 12}
        );

        // Test 12: All elements are equal
        test(
                new int[][]{
                        {5, 5},
                        {5},
                        {5, 5, 5}
                },
                new int[]{5, 5, 5, 5, 5, 5}
        );

        // Test 13: One array is much longer
        test(
                new int[][]{
                        {1},
                        {2, 3, 4, 5, 6, 7, 8},
                        {9}
                },
                new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}
        );

        // Test 14: Boundary values
        test(
                new int[][]{
                        {-100000, 0, 100000},
                        {-100000, 100000},
                        {0}
                },
                new int[]{
                        -100000, -100000, 0,
                        0, 100000, 100000
                }
        );

        // Test 15: Maximum total number of elements
        int k = 10;
        int elementsPerArray = 10000;

        int[][] largeInput = new int[k][elementsPerArray];
        int[] expected = new int[k * elementsPerArray];

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < elementsPerArray; j++) {
                largeInput[i][j] = j * k + i;
            }
        }

        for (int i = 0; i < expected.length; i++) {
            expected[i] = i;
        }

        test(largeInput, expected);

        System.out.println("All tests passed!");
    }

    private static void test(int[][] arrays, int[] expected) {
        String original = Arrays.deepToString(arrays);

        int[] actual = mergeKSortedArrays(arrays);

        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(
                    "Test failed for input: " + original
                            + "\nExpected: " + Arrays.toString(expected)
                            + "\nActual: " + Arrays.toString(actual)
            );
        }

        System.out.println("Test passed.");
    }
}
