
package days.day25;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * LeetCode 15 - 3Sum
 * Difficulty: Medium
 *
 * Given an integer array nums, return all unique triplets
 * [nums[i], nums[j], nums[k]] such that:
 *
 * i != j, i != k, j != k
 * nums[i] + nums[j] + nums[k] == 0
 *
 * The solution must not contain duplicate triplets.
 *
 * Example 1:
 * Input: nums = [-1, 0, 1, 2, -1, -4]
 * Output: [[-1, -1, 2], [-1, 0, 1]]
 *
 * Example 2:
 * Input: nums = [0, 1, 1]
 * Output: []
 *
 * Example 3:
 * Input: nums = [0, 0, 0]
 * Output: [[0, 0, 0]]
 *
 * Constraints:
 * 3 <= nums.length <= 3000
 * -100000 <= nums[i] <= 100000
 *
 * Approach: Sorting + Two Pointers
 *
 * Time complexity: O(n^2)
 * Auxiliary space: O(1) for the two-pointer scan,
 * excluding sorting overhead and the result list.
 */
public class ThreeSum {

    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int fixedElement = nums[i];

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = fixedElement + nums[left] + nums[right];

                if (sum == 0) {
                    List<Integer> combination = new ArrayList<>();
                    combination.add(fixedElement);
                    combination.add(nums[left]);
                    combination.add(nums[right]);
                    result.add(combination);

                    left++;
                    right--;

                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }

                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }

                } else if (sum > 0) {
                    right--;
                } else {
                    left++;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {

        // Test 1: Standard example
        test(
                new int[]{-1, 0, 1, 2, -1, -4},
                List.of(
                        List.of(-1, -1, 2),
                        List.of(-1, 0, 1)
                )
        );

        // Test 2: No valid triplets
        test(
                new int[]{0, 1, 1},
                List.of()
        );

        // Test 3: Three zeros
        test(
                new int[]{0, 0, 0},
                List.of(List.of(0, 0, 0))
        );

        // Test 4: Multiple zeros
        test(
                new int[]{0, 0, 0, 0, 0},
                List.of(List.of(0, 0, 0))
        );

        // Test 5: Only positive numbers
        test(
                new int[]{1, 2, 3, 4, 5},
                List.of()
        );

        // Test 6: Only negative numbers
        test(
                new int[]{-5, -4, -3, -2, -1},
                List.of()
        );

        // Test 7: Exactly one valid triplet
        test(
                new int[]{-2, 0, 2},
                List.of(List.of(-2, 0, 2))
        );

        // Test 8: Duplicate negative numbers
        test(
                new int[]{-2, -2, -2, 4, 4},
                List.of(List.of(-2, -2, 4))
        );

        // Test 9: Duplicate positive numbers
        test(
                new int[]{-4, 2, 2, 2, 2},
                List.of(List.of(-4, 2, 2))
        );

        // Test 10: Duplicates on all three positions
        test(
                new int[]{-2, -2, 0, 0, 2, 2},
                List.of(List.of(-2, 0, 2))
        );

        // Test 11: Multiple unique triplets
        test(
                new int[]{-3, -2, -1, 0, 1, 2, 3},
                List.of(
                        List.of(-3, 0, 3),
                        List.of(-3, 1, 2),
                        List.of(-2, -1, 3),
                        List.of(-2, 0, 2),
                        List.of(-1, 0, 1)
                )
        );

        // Test 12: Repeated values in a valid triplet
        test(
                new int[]{-2, 0, 1, 1, 2},
                List.of(
                        List.of(-2, 0, 2),
                        List.of(-2, 1, 1)
                )
        );

        // Test 13: Multiple triplets with duplicates
        test(
                new int[]{-1, -1, 0, 0, 0, 1, 1, 2},
                List.of(
                        List.of(-1, -1, 2),
                        List.of(-1, 0, 1),
                        List.of(0, 0, 0)
                )
        );

        // Test 14: Boundary values
        test(
                new int[]{-100000, 0, 100000},
                List.of(List.of(-100000, 0, 100000))
        );

        // Test 15: Maximum array length with duplicates
        test(
                new int[3000],
                List.of(List.of(0, 0, 0))
        );

        System.out.println("All tests passed!");
    }

    private static void test(
            int[] nums,
            List<List<Integer>> expected
    ) {
        int[] original = nums.clone();

        List<List<Integer>> actual = threeSum(nums);

        List<List<Integer>> normalizedActual = normalize(actual);
        List<List<Integer>> normalizedExpected = normalize(expected);

        if (!normalizedActual.equals(normalizedExpected)) {
            throw new AssertionError(
                    "Test failed for input: " + Arrays.toString(original)
                            + "\nExpected: " + expected
                            + "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }

    private static List<List<Integer>> normalize(
            List<List<Integer>> triplets
    ) {
        List<List<Integer>> normalized = new ArrayList<>();

        for (List<Integer> triplet : triplets) {
            List<Integer> sortedTriplet = new ArrayList<>(triplet);
            Collections.sort(sortedTriplet);
            normalized.add(sortedTriplet);
        }

        normalized.sort(
                Comparator.comparingInt((List<Integer> t) -> t.get(0))
                        .thenComparingInt(t -> t.get(1))
                        .thenComparingInt(t -> t.get(2))
        );

        return normalized;
    }
}
