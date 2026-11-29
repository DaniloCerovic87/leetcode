package days.day23;

import java.util.Arrays;

/**
 * LeetCode 167 - Two Sum II - Input Array Is Sorted
 * Difficulty: Medium
 * <p>
 * Given a 1-indexed array of integers numbers that is sorted
 * in non-decreasing order, find two numbers such that they
 * add up to a specific target number.
 * <p>
 * Return the indices of the two numbers, index1 and index2,
 * as an integer array [index1, index2].
 * <p>
 * Requirements:
 * - Exactly one solution exists.
 * - You may not use the same element twice.
 * - index1 < index2.
 * - You must use only constant extra space.
 * <p>
 * Example 1:
 * Input: numbers = [2, 7, 11, 15], target = 9
 * Output: [1, 2]
 * <p>
 * Example 2:
 * Input: numbers = [2, 3, 4], target = 6
 * Output: [1, 3]
 * <p>
 * Example 3:
 * Input: numbers = [-1, 0], target = -1
 * Output: [1, 2]
 * <p>
 * Constraints:
 * - 2 <= numbers.length <= 30_000
 * - -1000 <= numbers[i] <= 1000
 * - numbers is sorted in non-decreasing order.
 * - -1000 <= target <= 1000
 * - Exactly one solution exists.
 * <p>
 * Expected complexity:
 * Time: O(n)
 * Space: O(1)
 */
public class TwoSumII {

    public static int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int currentValue = numbers[left] + numbers[right];
            if (currentValue == target) {
                return new int[]{left + 1, right + 1};
            } else if (currentValue > target) {
                right--;
            } else {
                left++;
            }
        }

        return new int[]{};
    }

    public static void main(String[] args) {

        // Basic examples
        test(new int[]{2, 7, 11, 15}, 9,
                new int[]{1, 2});

        test(new int[]{2, 3, 4}, 6,
                new int[]{1, 3});

        test(new int[]{-1, 0}, -1,
                new int[]{1, 2});

        // Minimum array size
        test(new int[]{1, 2}, 3,
                new int[]{1, 2});

        // Duplicate elements
        test(new int[]{3, 3}, 6,
                new int[]{1, 2});

        test(new int[]{1, 2, 4, 4, 9}, 8,
                new int[]{3, 4});

        // Negative numbers
        test(new int[]{-8, -5, -3, -1}, -6,
                new int[]{2, 4});

        // Mixed positive and negative numbers
        test(new int[]{-10, -4, 0, 3, 8}, 4,
                new int[]{2, 5});

        // Target is zero
        test(new int[]{-5, -2, 0, 2, 8}, 0,
                new int[]{2, 4});

        // Solution at the beginning
        test(new int[]{1, 3, 7, 12, 20}, 4,
                new int[]{1, 2});

        // Solution at the end
        test(new int[]{1, 3, 7, 12, 20}, 32,
                new int[]{4, 5});

        // Solution in the middle
        test(new int[]{1, 3, 5, 8, 14, 20}, 13,
                new int[]{3, 4});

        // Solution at opposite ends
        test(new int[]{2, 3, 4, 7, 9, 11}, 13,
                new int[]{1, 6});

        // Multiple pointer movements required
        test(new int[]{1, 3, 5, 7, 12, 20}, 19,
                new int[]{4, 5});

        // Boundary values
        test(new int[]{-1000, -500, 0, 700, 1000}, 0,
                new int[]{1, 5});

        System.out.println("All tests passed!");
    }

    private static void test(
            int[] numbers, int target, int[] expected) {

        int[] actual = twoSum(numbers, target);

        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(
                    "Input: " + Arrays.toString(numbers)
                            + ", target: " + target
                            + ", expected: " + Arrays.toString(expected)
                            + ", actual: " + Arrays.toString(actual)
            );
        }

        System.out.println(
                "PASSED: " + Arrays.toString(numbers)
                        + ", target: " + target
        );
    }
}