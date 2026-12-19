package days.day43;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class AverageOfLevelsInBinaryTree {

    /*
     * LeetCode 637 - Average of Levels in Binary Tree
     * Difficulty: Easy
     *
     * Given the root of a binary tree, return the average
     * value of the nodes on each level in the form of
     * a list of doubles.
     *
     * Answers within 10^-5 of the actual answer
     * will be accepted.
     *
     * Example 1:
     *
     *         3
     *        / \
     *       9   20
     *          /  \
     *         15   7
     *
     * Output: [3.0, 14.5, 11.0]
     *
     * Explanation:
     * Level 0: 3 / 1 = 3.0
     * Level 1: (9 + 20) / 2 = 14.5
     * Level 2: (15 + 7) / 2 = 11.0
     *
     * Example 2:
     *
     *         1
     *        / \
     *       2   3
     *
     * Output: [1.0, 2.5]
     *
     * Constraints:
     * - The number of nodes is in the range [1, 10000].
     * - -2^31 <= Node.val <= 2^31 - 1
     */

    public static class TreeNode {

        int val;
        TreeNode left;
        TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static List<Double> averageOfLevels(TreeNode root) {
        List<Double> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            long sum = 0;

            for (int i = 0; i < levelSize; i++) {
                TreeNode current = queue.remove();

                sum += current.val;

                if (current.left != null) {
                    queue.offer(current.left);
                }

                if (current.right != null) {
                    queue.offer(current.right);
                }

            }
            result.add((double) sum / levelSize);
        }

        return result;
    }

    public static void main(String[] args) {

        // Test 1: Single positive node
        test(
                new TreeNode(5),
                List.of(5.0)
        );

        // Test 2: Single zero node
        test(
                new TreeNode(0),
                List.of(0.0)
        );

        // Test 3: Single negative node
        test(
                new TreeNode(-5),
                List.of(-5.0)
        );

        // Test 4: LeetCode example
        test(
                new TreeNode(3,
                        new TreeNode(9),
                        new TreeNode(20,
                                new TreeNode(15),
                                new TreeNode(7))),
                List.of(3.0, 14.5, 11.0)
        );

        // Test 5: Fractional average
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                List.of(1.0, 2.5)
        );

        // Test 6: Only left child
        test(
                new TreeNode(10,
                        new TreeNode(5),
                        null),
                List.of(10.0, 5.0)
        );

        // Test 7: Only right child
        test(
                new TreeNode(10,
                        null,
                        new TreeNode(20)),
                List.of(10.0, 20.0)
        );

        // Test 8: Perfect binary tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5)),
                        new TreeNode(3,
                                new TreeNode(6),
                                new TreeNode(7))),
                List.of(1.0, 2.5, 5.5)
        );

        // Test 9: Left-skewed tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(3,
                                        new TreeNode(4),
                                        null),
                                null),
                        null),
                List.of(1.0, 2.0, 3.0, 4.0)
        );

        // Test 10: Mixed positive and negative values
        test(
                new TreeNode(0,
                        new TreeNode(-10,
                                new TreeNode(-5),
                                new TreeNode(10)),
                        new TreeNode(20,
                                new TreeNode(15),
                                new TreeNode(-20))),
                List.of(0.0, 5.0, 0.0)
        );

        // Test 11: Duplicate values
        test(
                new TreeNode(7,
                        new TreeNode(7,
                                new TreeNode(7),
                                new TreeNode(7)),
                        new TreeNode(7)),
                List.of(7.0, 7.0, 7.0)
        );

        // Test 12: Sparse tree with fractional average
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5)),
                        new TreeNode(3,
                                null,
                                new TreeNode(8))),
                List.of(1.0, 2.5, 17.0 / 3)
        );

        // Test 13: Maximum integer values
        test(
                new TreeNode(Integer.MAX_VALUE,
                        new TreeNode(Integer.MAX_VALUE),
                        new TreeNode(Integer.MAX_VALUE)),
                List.of(
                        (double) Integer.MAX_VALUE,
                        (double) Integer.MAX_VALUE)
        );

        // Test 14: Minimum integer values
        test(
                new TreeNode(Integer.MIN_VALUE,
                        new TreeNode(Integer.MIN_VALUE),
                        new TreeNode(Integer.MIN_VALUE)),
                List.of(
                        (double) Integer.MIN_VALUE,
                        (double) Integer.MIN_VALUE)
        );

        // Test 15: Large complete binary tree
        int n = 10000;
        TreeNode[] nodes = new TreeNode[n];

        for (int i = 0; i < n; i++) {
            nodes[i] = new TreeNode(1000000000);
        }

        for (int i = 0; i < n; i++) {

            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < n) {
                nodes[i].left = nodes[left];
            }

            if (right < n) {
                nodes[i].right = nodes[right];
            }
        }

        List<Double> expected = new ArrayList<>();

        int remaining = n;
        int levelSize = 1;

        while (remaining > 0) {
            expected.add(1000000000.0);

            remaining -= Math.min(remaining, levelSize);
            levelSize *= 2;
        }

        test(nodes[0], expected);

        System.out.println("All 15 tests passed.");
    }

    private static void test(
            TreeNode root,
            List<Double> expected) {

        List<Double> actual = averageOfLevels(root);

        if (actual.size() != expected.size()) {
            throw new AssertionError(
                    "Expected: " + expected +
                            "\nActual: " + actual
            );
        }

        for (int i = 0; i < expected.size(); i++) {

            double difference = Math.abs(
                    expected.get(i) - actual.get(i)
            );

            if (!Double.isFinite(actual.get(i))
                    || difference > 1e-5) {
                throw new AssertionError(
                        "Mismatch at level " + i +
                                "\nExpected: " + expected +
                                "\nActual: " + actual
                );
            }
        }

        System.out.println("Test passed.");
    }
}