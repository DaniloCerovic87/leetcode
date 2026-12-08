
package days.day30;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * LeetCode 215 - Kth Largest Element in an Array
 * Difficulty: Medium
 * <p>
 * Given an integer array nums and an integer k,
 * return the kth largest element in the array.
 * <p>
 * Note that it is the kth largest element in the
 * sorted order, not the kth distinct element.
 * <p>
 * Solve the problem without sorting the entire array.
 * <p>
 * Example 1:
 * Input: nums = [3,2,1,5,6,4], k = 2
 * Output: 5
 * <p>
 * Example 2:
 * Input: nums = [3,2,3,1,2,4,5,5,6], k = 4
 * Output: 4
 * <p>
 * Example 3:
 * Input: nums = [5,5,4,3], k = 2
 * Output: 5
 * <p>
 * Constraints:
 * 1 <= k <= nums.length <= 100000
 * -10000 <= nums[i] <= 10000
 * <p>
 * Target time complexity: O(n log k) for k >= 2
 * Target space complexity: O(k)
 */
public class KthLargestElementInAnArray {

    public static int findKthLargest(int[] nums, int k) {
        Queue<Integer> priorityQueue = new PriorityQueue<>();

        for (int n : nums) {
            priorityQueue.offer(n);
            if (priorityQueue.size() > k) {
                priorityQueue.poll();
            }
        }

        return priorityQueue.peek();
    }

    public static void main(String[] args) {

        // Test 1: Standard example
        test(new int[]{3, 2, 1, 5, 6, 4}, 2, 5);

        // Test 2: Array with duplicates
        test(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4, 4);

        // Test 3: Single element
        test(new int[]{7}, 1, 7);

        // Test 4: Find the maximum
        test(new int[]{3, 8, 2, 9, 1}, 1, 9);

        // Test 5: Find the minimum
        test(new int[]{3, 8, 2, 9, 1}, 5, 1);

        // Test 6: All elements are equal
        test(new int[]{5, 5, 5, 5}, 3, 5);

        // Test 7: Negative numbers
        test(new int[]{-5, -2, -8, -1, -3}, 2, -2);

        // Test 8: Positive and negative numbers
        test(new int[]{-3, 7, 0, -1, 5}, 3, 0);

        // Test 9: Ascending order
        test(new int[]{1, 2, 3, 4, 5}, 2, 4);

        // Test 10: Descending order
        test(new int[]{5, 4, 3, 2, 1}, 3, 3);

        // Test 11: Duplicate maximum values
        test(new int[]{5, 5, 4, 3}, 2, 5);

        // Test 12: Multiple duplicate values
        test(new int[]{2, 2, 3, 3, 4, 4}, 4, 3);

        // Test 13: Boundary values
        test(new int[]{-10000, 0, 10000}, 2, 0);

        // Test 14: Two elements
        test(new int[]{2, 1}, 2, 1);

        // Test 15: Maximum input size
        int[] largeInput = new int[100000];

        for (int i = 0; i < largeInput.length; i++) {
            largeInput[i] = i % 20001 - 10000;
        }

        test(largeInput, 10, 9998);

        System.out.println("All tests passed!");
    }

    private static void test(int[] nums, int k, int expected) {
        String original = Arrays.toString(nums);

        int actual = findKthLargest(nums, k);

        if (actual != expected) {
            throw new AssertionError(
                    "Test failed for input: " + original
                            + "\nk: " + k
                            + "\nExpected: " + expected
                            + "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}
