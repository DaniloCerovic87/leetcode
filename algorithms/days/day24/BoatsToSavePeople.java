package days.day24;

import java.util.Arrays;

/**
 * LeetCode 881 - Boats to Save People
 * Difficulty: Medium
 *
 * You are given an array people where people[i] is
 * the weight of the ith person, and an integer limit
 * representing the maximum weight a boat can carry.
 *
 * Each boat carries at most two people at the same time,
 * provided that the sum of their weights is at most limit.
 *
 * Return the minimum number of boats required
 * to carry every person.
 *
 * Example 1:
 * Input: people = [1, 2], limit = 3
 * Output: 1
 *
 * Example 2:
 * Input: people = [3, 2, 2, 1], limit = 3
 * Output: 3
 *
 * Example 3:
 * Input: people = [3, 5, 3, 4], limit = 5
 * Output: 4
 *
 * Constraints:
 * - 1 <= people.length <= 50_000
 * - 1 <= people[i] <= limit <= 30_000
 */
public class BoatsToSavePeople {

    public static int numRescueBoats(int[] people, int limit) {
        int numOfBoats = 0;

        Arrays.sort(people);

        int left = 0;
        int right = people.length - 1;

        while (left <= right) {
            if (left == right) {
                numOfBoats++;
                return numOfBoats;
            }

            int leftWeight = people[left];
            int rightWeight = people[right];

            if (leftWeight + rightWeight <= limit) {
                left++;
            }
            right--;
            numOfBoats++;
        }


        return numOfBoats;
    }

    public static void main(String[] args) {

        // 1. Two people sharing one boat
        test(new int[]{1, 2}, 3, 1);

        // 2. Standard LeetCode example
        test(new int[]{3, 2, 2, 1}, 3, 3);

        // 3. Everyone needs a separate boat
        test(new int[]{3, 5, 3, 4}, 5, 4);

        // 4. Single person
        test(new int[]{5}, 5, 1);

        // 5. Two people exceeding the limit
        test(new int[]{3, 4}, 5, 2);

        // 6. Equal weights - even number of people
        test(new int[]{2, 2, 2, 2}, 4, 2);

        // 7. Equal weights - odd number of people
        test(new int[]{2, 2, 2, 2, 2}, 4, 3);

        // 8. Everyone has the maximum allowed weight
        test(new int[]{5, 5, 5, 5}, 5, 4);

        // 9. Everyone has the minimum weight
        test(new int[]{1, 1, 1, 1, 1}, 10, 3);

        // 10. Strictly increasing weights
        test(new int[]{1, 2, 3, 4, 5}, 6, 3);

        // 11. Strictly decreasing weights
        test(new int[]{5, 4, 3, 2, 1}, 6, 3);

        // 12. Mixed weights
        test(new int[]{5, 1, 4, 2, 3, 3}, 6, 3);

        // 13. One heavy person and several light people
        test(new int[]{10, 1, 1, 1, 1}, 10, 3);

        // 14. Some people can share boats, others cannot
        test(new int[]{2, 4, 2, 5, 3, 1}, 5, 4);

        // 15. Maximum input size
        int[] largeArray = new int[50_000];
        Arrays.fill(largeArray, 15_000);

        test(largeArray, 30_000, 25_000);

        System.out.println("All tests passed!");
    }

    private static void test(int[] people, int limit, int expected) {

        int[] input = people.clone();

        int actual = numRescueBoats(people, limit);

        String inputDescription = input.length <= 20
                ? Arrays.toString(input)
                : "Array of length " + input.length;

        if (actual != expected) {
            throw new AssertionError(
                    "Input: " + inputDescription
                            + ", limit: " + limit
                            + ", expected: " + expected
                            + ", actual: " + actual
            );
        }

        System.out.println(
                "PASSED: " + inputDescription
                        + ", limit: " + limit
                        + ", boats: " + actual
        );
    }
}