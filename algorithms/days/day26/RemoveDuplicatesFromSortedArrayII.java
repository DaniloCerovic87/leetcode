
package days.day26;

import java.util.Arrays;

/**
 * LeetCode 80 - Remove Duplicates from Sorted Array II
 * Difficulty: Medium
 *
 * Given an integer array nums sorted in non-decreasing
 * order, remove duplicates in-place such that each
 * unique element appears at most twice.
 *
 * The relative order of the elements must remain the same.
 *
 * Return k, the number of elements remaining after
 * removing the extra duplicates.
 *
 * The first k elements of nums must contain the result.
 * Elements beyond index k - 1 do not matter.
 *
 * Example 1:
 * Input: nums = [1, 1, 1, 2, 2, 3]
 * Output: k = 5, nums = [1, 1, 2, 2, 3, _]
 *
 * Example 2:
 * Input: nums = [0, 0, 1, 1, 1, 1, 2, 3, 3]
 * Output: k = 7, nums = [0, 0, 1, 1, 2, 3, 3, _, _]
 *
 * Constraints:
 * 1 <= nums.length <= 30000
 * -10000 <= nums[i] <= 10000
 * nums is sorted in non-decreasing order.
 *
 * Approach: Two Pointers (Read & Write)
 *
 * Time complexity: O(n)
 * Space complexity: O(1)
 */
public class RemoveDuplicatesFromSortedArrayII {

    public static int removeDuplicates(int[] nums) {
        int write = 0;

        for (int read = 0; read < nums.length; read++) {
            if (write < 2 || nums[read] != nums[write - 2]) {
                nums[write] = nums[read];
                write++;
            }
        }

        return write;
    }

    public static void main(String[] args) {

        // Test 1: Standard example
        test(
                new int[]{1, 1, 1, 2, 2, 3},
                new int[]{1, 1, 2, 2, 3}
        );

        // Test 2: Multiple duplicate groups
        test(
                new int[]{0, 0, 1, 1, 1, 1, 2, 3, 3},
                new int[]{0, 0, 1, 1, 2, 3, 3}
        );

        // Test 3: Single element
        test(
                new int[]{1},
                new int[]{1}
        );

        // Test 4: Two identical elements
        test(
                new int[]{1, 1},
                new int[]{1, 1}
        );

        // Test 5: Three identical elements
        test(
                new int[]{1, 1, 1},
                new int[]{1, 1}
        );

        // Test 6: No duplicates
        test(
                new int[]{1, 2, 3, 4, 5},
                new int[]{1, 2, 3, 4, 5}
        );

        // Test 7: All elements identical
        test(
                new int[]{5, 5, 5, 5, 5},
                new int[]{5, 5}
        );

        // Test 8: Exactly two occurrences of each value
        test(
                new int[]{1, 1, 2, 2, 3, 3},
                new int[]{1, 1, 2, 2, 3, 3}
        );

        // Test 9: Negative numbers
        test(
                new int[]{-3, -3, -3, -2, -1, -1, -1},
                new int[]{-3, -3, -2, -1, -1}
        );

        // Test 10: Duplicates at the beginning
        test(
                new int[]{1, 1, 1, 1, 2, 3, 4},
                new int[]{1, 1, 2, 3, 4}
        );

        // Test 11: Duplicates at the end
        test(
                new int[]{1, 2, 3, 4, 4, 4, 4},
                new int[]{1, 2, 3, 4, 4}
        );

        // Test 12: Multiple groups with extra duplicates
        test(
                new int[]{1, 1, 1, 2, 2, 2, 3, 3, 3},
                new int[]{1, 1, 2, 2, 3, 3}
        );

        // Test 13: Mixed group sizes
        test(
                new int[]{1, 2, 2, 3, 3, 3, 4, 5, 5},
                new int[]{1, 2, 2, 3, 3, 4, 5, 5}
        );

        // Test 14: Boundary values
        test(
                new int[]{
                        -10000, -10000, -10000,
                        0, 10000, 10000, 10000
                },
                new int[]{-10000, -10000, 0, 10000, 10000}
        );

        // Test 15: Maximum array length
        test(
                new int[30000],
                new int[]{0, 0}
        );

        System.out.println("All tests passed!");
    }

    private static void test(int[] nums, int[] expected) {
        int[] original = nums.clone();

        int k = removeDuplicates(nums);

        if (k != expected.length) {
            throw new AssertionError(
                    "Incorrect length for input: "
                            + Arrays.toString(original)
                            + "\nExpected: " + expected.length
                            + "\nActual: " + k
            );
        }

        int[] actual = Arrays.copyOf(nums, k);

        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(
                    "Test failed for input: "
                            + Arrays.toString(original)
                            + "\nExpected: "
                            + Arrays.toString(expected)
                            + "\nActual: "
                            + Arrays.toString(actual)
            );
        }

        System.out.println("Test passed.");
    }
}
