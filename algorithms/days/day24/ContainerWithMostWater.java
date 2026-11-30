package days.day24;

import java.util.Arrays;

/**
 * LeetCode 11 - Container With Most Water
 * Difficulty: Medium
 * <p>
 * You are given an integer array height of length n.
 * Each element represents the height of a vertical line
 * at position i.
 * <p>
 * Find two lines that, together with the x-axis,
 * form a container that holds the maximum amount of water.
 * <p>
 * Return the maximum amount of water a container can store.
 * <p>
 * You may not tilt the container.
 * <p>
 * Area formula:
 * area = (right - left) * min(height[left], height[right])
 * <p>
 * Example 1:
 * Input: height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
 * Output: 49
 * <p>
 * Example 2:
 * Input: height = [1, 1]
 * Output: 1
 * <p>
 * Constraints:
 * - n == height.length
 * - 2 <= n <= 100_000
 * - 0 <= height[i] <= 10_000
 * <p>
 * Expected complexity:
 * Time: O(n)
 * Space: O(1)
 */
public class ContainerWithMostWater {

    public static int maxArea(int[] height) {
        int maxArea = 0;

        int left = 0;
        int right = height.length - 1;

        while (left < right) {
            int distance = right - left;

            int leftHeight = height[left];
            int rightHeight = height[right];

            int currentArea = distance * Math.min(leftHeight, rightHeight);

            if (currentArea > maxArea) {
                maxArea = currentArea;
            }

            if (leftHeight > rightHeight) {
                right--;
            } else {
                left++;
            }
        }

        return maxArea;
    }

    public static void main(String[] args) {

        // 1. Standard LeetCode example
        test(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}, 49);

        // 2. Minimum array size
        test(new int[]{1, 1}, 1);

        // 3. Two different heights
        test(new int[]{3, 7}, 3);

        // 4. All heights are zero
        test(new int[]{0, 0, 0, 0}, 0);

        // 5. Equal heights
        test(new int[]{5, 5, 5, 5, 5}, 20);

        // 6. Strictly increasing heights
        test(new int[]{1, 2, 3, 4, 5}, 6);

        // 7. Strictly decreasing heights
        test(new int[]{5, 4, 3, 2, 1}, 6);

        // 8. Maximum area at opposite ends
        test(new int[]{10, 1, 2, 1, 10}, 40);

        // 9. Maximum area between adjacent lines
        test(new int[]{1, 10, 10, 1}, 10);

        // 10. Zero heights at both ends
        test(new int[]{0, 5, 2, 5, 0}, 10);

        // 11. Example from our discussion
        test(new int[]{3, 8, 4, 6, 5}, 15);

        // 12. Another example from our discussion
        test(new int[]{2, 9, 10, 8, 6}, 18);

        // 13. Maximum area found in the last iteration
        test(new int[]{2, 1, 10000, 10000, 1, 3}, 10000);

        // 14. Alternating heights
        test(new int[]{1, 7, 1, 7, 1, 7, 1}, 28);

        // 15. Maximum input size and height
        int[] largeArray = new int[100_000];
        Arrays.fill(largeArray, 10_000);

        test(largeArray, 999_990_000);

        System.out.println("All tests passed!");
    }

    private static void test(int[] height, int expected) {

        int actual = maxArea(height);

        String input = height.length <= 20
                ? Arrays.toString(height)
                : "Array of length " + height.length;

        if (actual != expected) {
            throw new AssertionError(
                    "Input: " + input
                            + ", expected: " + expected
                            + ", actual: " + actual
            );
        }

        System.out.println(
                "PASSED: " + input
                        + ", maxArea: " + actual
        );
    }
}